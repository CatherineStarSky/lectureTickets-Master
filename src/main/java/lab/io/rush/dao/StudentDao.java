package lab.io.rush.dao;

import java.util.List;

import lab.io.rush.model.Student;

/**
 * 学生数据层接口
 * @author cqy
 */
public interface StudentDao {

	boolean insert(Student student);

	Student selectById(String sid);

	Student selectByIdAndPassword(String sid, String password);

	void updatePassword(String sid, String hashedPassword);

	List<Student> listAll();
}
