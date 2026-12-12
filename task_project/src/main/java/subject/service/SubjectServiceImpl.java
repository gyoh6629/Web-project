package subject.service;

import java.util.List;

import subject.dao.SubjectDAO;
import subject.dao.SubjectDAOImpl;
import subject.vo.SubjectVO;
import task.dao.TaskDAO;
import task.dao.TaskDAOImpl;

public class SubjectServiceImpl implements SubjectService {

	private SubjectDAO subjectDao;
	private TaskDAO taskDao;
	
	public SubjectServiceImpl() {
		this.subjectDao = new SubjectDAOImpl();
		this.taskDao = new TaskDAOImpl();
	}
	
	@Override
	public boolean add(SubjectVO subject) {
		if(subjectDao.checkName(subject))
			return false;
		
		subjectDao.save(subject);
		return true;
	}

	@Override
	public boolean delete(int subjectNo) {
		if(taskDao.checkTaskBySubject(subjectNo))
			return false;

		subjectDao.delete(subjectNo);
		return true;
	}

	@Override
	public boolean update(SubjectVO subject) {
		if(taskDao.checkTaskBySubject(subject.getSubjectNo()))
			return false;
		
		subjectDao.update(subject);
		return true;
	}

	@Override
	public List<SubjectVO> findAll(String memberId) {
		return subjectDao.findAll(memberId);
	}
	
	@Override
	public String findByNo(int subjectNo) {
		return subjectDao.findByNo(subjectNo);
	}

}
