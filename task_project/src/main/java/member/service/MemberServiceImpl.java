package member.service;

import member.dao.MemberDAO;
import member.dao.MemberDAOImpl;
import member.vo.MemberVO;

public class MemberServiceImpl implements MemberService {

	private MemberDAO memberDao;
	
	public MemberServiceImpl() {
		this.memberDao = new MemberDAOImpl();
	}
	
	@Override
	public boolean join(MemberVO member) {
		
		if(memberDao.checkId(member.getId()))
			return false;
		
		memberDao.save(member);
		return true;
	}

	@Override
	public boolean login(MemberVO member) {
		if(memberDao.checkIdandPassword(member))
			return true;
		
		return false;
	}

	@Override
	public void withdrawal(MemberVO member) {
		
		if(memberDao.checkIdandPassword(member))
			memberDao.delete(member);
	}

}
