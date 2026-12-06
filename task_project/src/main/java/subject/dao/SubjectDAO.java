package subject.dao;

import java.util.List;

import subject.vo.SubjectVO;

public interface SubjectDAO {

	void save(SubjectVO subject);
	void delete(SubjectVO subject);
	void update(SubjectVO subject);
	boolean checkName(SubjectVO subject);
	List<SubjectVO> findAll(String memberId);
}
