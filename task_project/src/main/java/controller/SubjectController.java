package controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import subject.service.SubjectService;
import subject.service.SubjectServiceImpl;
import subject.vo.SubjectVO;

public class SubjectController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String memberId = (String) request.getSession().getAttribute("memberId");
		
		SubjectService subjectService = new SubjectServiceImpl();
		List<SubjectVO> subjectList = subjectService.findAll(memberId);
		
		request.setAttribute("subjectList", subjectList);
		
		return "/subject/subjectForm.jsp";
	}

}
