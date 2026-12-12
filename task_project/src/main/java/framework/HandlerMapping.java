package framework;

import java.util.HashMap;
import java.util.Map;

import controller.Controller;
import controller.DetailController;
import controller.DetailProcessController;
import controller.JoinController;
import controller.JoinProcessController;
import controller.LoginController;
import controller.LoginProcessController;
import controller.LogoutController;
import controller.SubjectController;
import controller.SubjectProcessController;
import controller.TaskAddController;
import controller.TaskAddProcessController;
import controller.TaskMainController;

public class HandlerMapping {

	private Map<String, Controller>mappings;
	
	public HandlerMapping() {
		mappings = new HashMap<String, Controller>();
		
		mappings.put("/member/join.do", new JoinController());
		mappings.put("/member/joinProcess.do", new JoinProcessController());
		mappings.put("/member/login.do", new LoginController());
		mappings.put("/member/loginProcess.do", new LoginProcessController());
		mappings.put("/member/logout.do", new LogoutController());
		mappings.put("/task/main.do", new TaskMainController());
		mappings.put("/task/subject.do", new SubjectController());
		mappings.put("/task/subjectProcess.do", new SubjectProcessController());
		mappings.put("/task/addTask.do", new TaskAddController());
		mappings.put("/task/addTaskProcess.do", new TaskAddProcessController());
		mappings.put("/task/detail.do", new DetailController());
		mappings.put("/task/detailProcess.do", new DetailProcessController());
	}
	
	public Controller getController(String uri) {
		return mappings.get(uri);
	}
}
