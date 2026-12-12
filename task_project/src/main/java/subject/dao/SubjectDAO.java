package subject.dao;

import java.util.List;

import subject.vo.SubjectVO;

public interface SubjectDAO {

	void save(SubjectVO subject);
	boolean delete(int subjectNo);
	boolean update(SubjectVO subject);
	boolean checkName(SubjectVO subject);
	List<SubjectVO> findAll(String memberId);
	String findByNo(int subjectNo);
}
