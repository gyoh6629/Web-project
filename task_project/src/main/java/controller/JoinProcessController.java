package controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import member.service.MemberService;
import member.service.MemberServiceImpl;
import member.vo.MemberVO;

public class JoinProcessController implements Controller {

	@Override
	public String handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		String id = request.getParameter("id");
		String password = request.getParameter("password");
		MemberVO member = new MemberVO(id, password);
		
		MemberService memberService = new MemberServiceImpl();
		if(memberService.join(member)) {
			request.setAttribute("msg", "회원가입이 완료되었습니다.");
			request.setAttribute("url", "/");
		} else {
			request.setAttribute("msg", "중복된 아이디입니다.");
			request.setAttribute("url", "/member/join.do");
		}
		return "/common/alert.jsp";
	}

}
