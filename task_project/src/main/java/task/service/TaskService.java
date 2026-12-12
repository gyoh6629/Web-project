package task.service;

import java.util.List;

import task.vo.TaskVO;

public interface TaskService {

	boolean add (TaskVO task);
	void delete (TaskVO task);
	void update (TaskVO task);
	List<TaskVO> taskList(String memberId);
	List<TaskVO> findBySubject(String memberId, int subject_no);
	TaskVO detailTask(int taskNo);
}
