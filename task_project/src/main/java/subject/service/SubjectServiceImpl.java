package subject.service;

import java.util.List;

import subject.dao.SubjectDAO;
import subject.dao.SubjectDAOImpl;
import subject.vo.SubjectVO;

public class SubjectServiceImpl implements SubjectService {

	private SubjectDAO subjectDao;
	
	public SubjectServiceImpl() {
		this.subjectDao = new SubjectDAOImpl();
	}
	
	@Override
	public boolean add(SubjectVO subject) {
		if(subjectDao.checkName(subject))
			return false;
		
		subjectDao.save(subject);
		return true;
	}

	@Override
	public void delete(SubjectVO subject) {
		subjectDao.delete(subject);
	}

	@Override
	public void update(SubjectVO subject) {
		subjectDao.update(subject);
	}

	@Override
	public List<SubjectVO> findAll(String memberId) {
		return subjectDao.findAll(memberId);
	}

}
