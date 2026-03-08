-- --------------------------------------------------------
-- 大学讲坛票务系统 - 数据库初始化脚本
-- 兼容 MariaDB / MySQL
-- 说明：讲坛系统数据库初始化脚本
-- --------------------------------------------------------

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET NAMES utf8mb4 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE */;

-- 创建数据库
DROP DATABASE IF EXISTS `moana`;
CREATE DATABASE IF NOT EXISTS `moana` /*!40100 DEFAULT CHARACTER SET utf8mb4 */;
USE `moana`;

-- --------------------------------------------------------
-- 辅导员表
-- --------------------------------------------------------
DROP TABLE IF EXISTS `counselor`;
CREATE TABLE `counselor` (
  `cid` varchar(64) NOT NULL COMMENT '辅导员ID',
  `name` varchar(64) DEFAULT NULL,
  `password` varchar(128) DEFAULT NULL,
  PRIMARY KEY (`cid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- --------------------------------------------------------
-- 学生表
-- --------------------------------------------------------
DROP TABLE IF EXISTS `student`;
CREATE TABLE `student` (
  `sid` varchar(64) NOT NULL COMMENT '学生ID',
  `name` varchar(64) DEFAULT NULL,
  `password` varchar(128) DEFAULT NULL,
  `email` varchar(128) DEFAULT NULL COMMENT '联系邮箱，用于抢票通知',
  PRIMARY KEY (`sid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- --------------------------------------------------------
-- 讲坛表
-- --------------------------------------------------------
DROP TABLE IF EXISTS `lecture_forum`;
CREATE TABLE `lecture_forum` (
  `fid` varchar(32) NOT NULL COMMENT '讲坛ID',
  `name` varchar(255) DEFAULT NULL COMMENT '讲坛名称',
  `time` timestamp NULL DEFAULT NULL COMMENT '讲坛开始时间',
  `ticketGrabbingStartTime` timestamp NULL DEFAULT NULL COMMENT '开始抢票时间',
  `location` varchar(255) DEFAULT NULL COMMENT '地点',
  `totalNum` int(11) NOT NULL DEFAULT 0 COMMENT '总票数',
  `num` int(11) NOT NULL DEFAULT 0 COMMENT '剩余票数',
  `intro` text COMMENT '简介',
  `imageUrl` varchar(512) DEFAULT NULL COMMENT '封面图片URL',
  `adminCid` varchar(64) DEFAULT NULL COMMENT '发布讲坛的辅导员ID',
  `durationMinutes` int(11) NOT NULL DEFAULT 120 COMMENT '持续时长(分钟)',
  `latitude` double DEFAULT NULL COMMENT '纬度',
  `longitude` double DEFAULT NULL COMMENT '经度',
  `checkInRadiusMeters` int(11) NOT NULL DEFAULT 100 COMMENT '打卡半径(米)',
  PRIMARY KEY (`fid`),
  KEY `idx_adminCid` (`adminCid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- --------------------------------------------------------
-- 购票记录表
-- --------------------------------------------------------
DROP TABLE IF EXISTS `purchase_record`;
CREATE TABLE `purchase_record` (
  `id` varchar(32) NOT NULL,
  `uid` varchar(64) NOT NULL COMMENT '学生ID',
  `fid` varchar(32) NOT NULL COMMENT '讲坛ID',
  `num` int(11) NOT NULL COMMENT '购买数量',
  `purchaseTime` timestamp NULL DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idx_uid_fid` (`uid`, `fid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- --------------------------------------------------------
-- 讲坛观看记录表（打卡/观看完成）
-- --------------------------------------------------------
DROP TABLE IF EXISTS `lecture_watch_record`;
CREATE TABLE `lecture_watch_record` (
  `id` varchar(32) NOT NULL,
  `uid` varchar(64) NOT NULL COMMENT '学生ID',
  `fid` varchar(32) NOT NULL COMMENT '讲坛ID',
  `watchTime` timestamp NULL DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_uid_fid` (`uid`, `fid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- --------------------------------------------------------
-- 读后感表
-- --------------------------------------------------------
DROP TABLE IF EXISTS `reflection`;
CREATE TABLE `reflection` (
  `id` varchar(32) NOT NULL,
  `uid` varchar(64) NOT NULL COMMENT '学生ID',
  `fid` varchar(32) NOT NULL COMMENT '讲坛ID',
  `content` text COMMENT '读后感内容',
  `submitTime` timestamp NULL DEFAULT NULL,
  `score` int(11) NOT NULL DEFAULT -1 COMMENT '-1未评分，>=60合格获1学分',
  `reviewerCid` varchar(64) DEFAULT NULL COMMENT '评分辅导员ID',
  `reviewTime` timestamp NULL DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_uid_fid` (`uid`, `fid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- --------------------------------------------------------
-- DataNucleus 序列表（用于 UUID 生成等）
-- --------------------------------------------------------
DROP TABLE IF EXISTS `sequence_table`;
CREATE TABLE `sequence_table` (
  `SEQUENCE_NAME` varchar(255) NOT NULL,
  `NEXT_VAL` bigint(20) NOT NULL,
  PRIMARY KEY (`SEQUENCE_NAME`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

/*!40101 SET SQL_MODE=IFNULL(@OLD_SQL_MODE, '') */;
/*!40014 SET FOREIGN_KEY_CHECKS=IF(@OLD_FOREIGN_KEY_CHECKS IS NULL, 1, @OLD_FOREIGN_KEY_CHECKS) */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
