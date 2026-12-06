package subject.service;

import java.util.List;

import subject.vo.SubjectVO;

public interface SubjectService {

	boolean add(SubjectVO subject);
	void delete(SubjectVO subject);
	void update(SubjectVO subject);
	List<SubjectVO> findAll(String memberId);
}
