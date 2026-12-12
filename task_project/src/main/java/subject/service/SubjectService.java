package subject.service;

import java.util.List;

import subject.vo.SubjectVO;

public interface SubjectService {

	boolean add(SubjectVO subject);
	boolean delete(int subjectNo);
	boolean update(SubjectVO subject);
	List<SubjectVO> findAll(String memberId);
	String findByNo(int subjectNo);
}
