package controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import subject.service.SubjectService;
import subject.service.SubjectServiceImpl;
import subject.vo.SubjectVO;
import task.service.TaskService;
import task.service.TaskServiceImpl;
import task.vo.TaskVO;

public class TaskMainController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String memberId = (String) request.getSession().getAttribute("memberId");
		
		SubjectService subjectService = new SubjectServiceImpl();
		List<SubjectVO> subjectList = subjectService.findAll(memberId);
		
		if(subjectList.isEmpty()) {
			return "redirect:/task/subject.do";
		} else {
			TaskService taskService = new TaskServiceImpl();
			
			List<TaskVO> taskList = taskService.taskList(memberId);
			request.setAttribute("taskList", taskList);
			request.setAttribute("subjectList", subjectList);
			
			return "/task/main.jsp";
		}
		
	}

}
