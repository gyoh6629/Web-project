package controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import subject.service.SubjectServiceImpl;
import subject.vo.SubjectVO;
import task.service.TaskService;
import task.service.TaskServiceImpl;
import task.vo.TaskVO;

public class DetailController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String memberId = (String) request.getSession().getAttribute("memberId");
		int taskNo = Integer.parseInt(request.getParameter("taskNo"));

		List<SubjectVO> subjectList = new SubjectServiceImpl().findAll(memberId);

		TaskVO detailTask = new TaskServiceImpl().detailTask(taskNo);

		request.setAttribute("subjectList", subjectList);
		request.setAttribute("task", detailTask);
		
		return "/task/taskForm.jsp";
	}

}
