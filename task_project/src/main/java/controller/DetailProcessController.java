package controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import task.service.TaskServiceImpl;
import task.vo.TaskVO;

public class DetailProcessController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		int taskNo = Integer.parseInt(request.getParameter("taskNo"));
		int subjectNo = Integer.parseInt(request.getParameter("subjectNo"));
		String title = request.getParameter("title");
		String content = request.getParameter("content");
		String dueDate = request.getParameter("dueDate");
		String isCompleted = request.getParameter("isCompleted");

		TaskVO task = new TaskVO();
		task.setTaskNo(taskNo);
		task.setSubjectNo(subjectNo);
		task.setTitle(title);
		task.setContent(content);
		task.setDueDate(dueDate);
		task.setIsCompleted(isCompleted);

		new TaskServiceImpl().update(task);
		
		return "redirect:/task/main.do";
	}

}
