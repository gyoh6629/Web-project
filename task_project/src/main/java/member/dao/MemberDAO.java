package member.dao;

import member.vo.MemberVO;

public interface MemberDAO {

	void save(MemberVO member);
	void delete(MemberVO member);
	boolean checkId(String id);
	boolean checkIdandPassword(MemberVO member);
	
}
