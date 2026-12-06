package member.service;

import member.vo.MemberVO;

public interface MemberService {

	boolean join(MemberVO member);
	boolean login(MemberVO member);
	void withdrawal(MemberVO member);
	
}
