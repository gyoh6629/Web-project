package task.dao;

import java.util.List;

import task.vo.TaskVO;

public interface TaskDAO {

	void save(TaskVO task);
	void delete(TaskVO task);
	void update(TaskVO task);
	List<TaskVO> findAll(String memberId);
	List<TaskVO> findBySubject(String memberId, int subjectNo);
	TaskVO infoTask(int taskNo);
	boolean checkTaskByMember(String memberId);
	boolean checkTaskBySubject(int subjectNo);
}
