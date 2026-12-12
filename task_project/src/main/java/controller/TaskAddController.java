package controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import subject.service.SubjectServiceImpl;
import subject.vo.SubjectVO;

public class TaskAddController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String memberId = (String) request.getSession().getAttribute("memberId");
		
		List<SubjectVO> subjectList = new SubjectServiceImpl().findAll(memberId);
		
		request.setAttribute("subjectList", subjectList);
		
		return "/task/taskForm.jsp";
	}

}
