package controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import subject.service.SubjectServiceImpl;
import task.service.TaskService;
import task.service.TaskServiceImpl;
import task.vo.TaskVO;

public class TaskAddProcessController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String memberId = (String) request.getSession().getAttribute("memberId");

		int subjectNo = Integer.parseInt(request.getParameter("subjectNo"));
		String title = request.getParameter("title");
		String dueDate = request.getParameter("dueDate");
		String content = request.getParameter("content");

		TaskVO task = new TaskVO();
		task.setMemberId(memberId);
		task.setSubjectNo(subjectNo);
		task.setTitle(title);
		task.setContent(content);
		task.setDueDate(dueDate);

		new TaskServiceImpl().add(task);

		return "redirect:/task/main.do";
		
	}

}
