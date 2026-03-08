package lab.io.rush.service.impl;

import java.sql.Timestamp;
import java.util.List;

import lab.io.rush.dao.LectureForumDao;
import lab.io.rush.dao.StudentDao;
import lab.io.rush.model.LectureForum;
import lab.io.rush.model.Student;
import lab.io.rush.service.EmailService;
import lab.io.rush.service.TicketRedisService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

/**
 * 抢票定时任务：提前5分钟邮件通知、抢票开始移入Redis、结束移出
 * @author cqy
 */
@Service
public class TicketScheduleServiceImpl {

	private static final long FIVE_MIN_MS = 5 * 60 * 1000L;

	@Autowired
	private LectureForumDao lectureForumDao;
	@Autowired
	private StudentDao studentDao;
	@Autowired
	private EmailService emailService;
	@Autowired
	private TicketRedisService ticketRedisService;

	/** 已发送5分钟提醒的讲坛 fid，格式 fid:minute */
	private static final java.util.Set<String> NOTIFIED = java.util.Collections.newSetFromMap(new java.util.concurrent.ConcurrentHashMap<String, Boolean>());

	/**
	 * 每分钟执行：1. 抢票前5分钟发邮件 2. 抢票开始移入Redis 3. 抢票结束移出Redis
	 */
	@Scheduled(fixedRate = 60000)
	public void run() {
		long now = System.currentTimeMillis();
		long fiveMinLater = now + FIVE_MIN_MS;
		List<LectureForum> forums = lectureForumDao.selectAll();
		if (forums == null) return;

		for (LectureForum f : forums) {
			Timestamp grabStart = f.getTicketGrabbingStartTime();
			Timestamp forumTime = f.getTime();
			if (grabStart == null) continue;

			long grabMs = grabStart.getTime();
			long forumMs = forumTime != null ? forumTime.getTime() : Long.MAX_VALUE;

			// 1. 抢票前5分钟发邮件
			if (now <= grabMs && grabMs <= fiveMinLater) {
				String key = f.getFid() + ":" + (grabMs / 60000);
				if (NOTIFIED.add(key)) {
					sendGrabNotifyEmails(f);
				}
			}

			// 2. 抢票开始：移入 Redis
			if (now >= grabMs && forumMs > now && f.getNum() > 0 && !ticketRedisService.isLoadedInRedis(f.getFid())) {
				ticketRedisService.loadToRedis(f.getFid(), f.getNum());
			}

			// 3. 抢票结束：讲坛已开始或票已抢完，移出 Redis 并同步 DB
			if (ticketRedisService.isLoadedInRedis(f.getFid())) {
				int redisRem = ticketRedisService.getRedisRemaining(f.getFid());
				boolean ended = forumMs <= now || redisRem <= 0;
				if (ended) {
					ticketRedisService.removeFromRedis(f.getFid());
					if (redisRem >= 0) {
						lectureForumDao.setNum(f.getFid(), redisRem);
					}
				}
			}
		}
	}

	private void sendGrabNotifyEmails(LectureForum f) {
		List<Student> students = studentDao.listAll();
		if (students == null) return;
		String title = "讲坛抢票提醒";
		String content = String.format("您好！讲坛《%s》将于5分钟后（%s）开始抢票，请准时参与。", f.getName(), f.getTicketGrabbingStartTime());
		for (Student s : students) {
			if (s.getEmail() != null && !s.getEmail().isEmpty()) {
				try {
					emailService.sendEmail(s.getEmail(), title, content);
				} catch (Exception ignored) {}
			}
		}
	}
}
