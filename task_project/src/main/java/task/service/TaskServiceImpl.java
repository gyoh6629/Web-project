package task.service;

import java.util.List;

import task.dao.TaskDAO;
import task.dao.TaskDAOImpl;
import task.vo.TaskVO;

public class TaskServiceImpl implements TaskService {
	
	private TaskDAO taskDao;

	public TaskServiceImpl() {
		this.taskDao = new TaskDAOImpl();
	}
	
	@Override
	public boolean add(TaskVO task) {
		taskDao.save(task);
		return true;
	}

	@Override
	public void delete(TaskVO task) {
		taskDao.delete(task);
	}

	@Override
	public void update(TaskVO task) {
		taskDao.update(task);
	}

	@Override
	public List<TaskVO> taskList(String memberId) {
		return taskDao.findAll(memberId);
	}

	@Override
	public List<TaskVO> findBySubject(String memberId, int subjectNo) {
		return taskDao.findBySubject(memberId, subjectNo);
	}
	
	@Override
	public TaskVO detailTask(int taskNo) {
		return taskDao.infoTask(taskNo);
	}
	
}
