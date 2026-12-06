package controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import member.service.MemberService;
import member.service.MemberServiceImpl;
import member.vo.MemberVO;

public class LoginProcessController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String id = request.getParameter("id");
		String password = request.getParameter("password");
		MemberVO member = new MemberVO(id, password);
		
		MemberService memberService = new MemberServiceImpl();
		if(memberService.login(member)) {
			HttpSession session = request.getSession();
			session.setAttribute("memberId", id);
			return "redirect:/";
		} else {
			request.setAttribute("msg", "로그인에 실패하였습니다.");
			request.setAttribute("url", "/member/login.do");
			return "/common/alert.jsp";
		}
		
	}

}
