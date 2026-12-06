package member.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import member.vo.MemberVO;
import util.ConnectionFactory;

public class MemberDAOImpl implements MemberDAO {

	@Override
	public void save(MemberVO member) {
		
		String sql  = "insert into p_member(id, password) ";
		       sql += "  values(?, ?) ";
		
		try(
			Connection conn = new ConnectionFactory().getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, member.getId());
			pstmt.setString(2, member.getPassword());
			pstmt.executeUpdate();
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		       
	}

	@Override
	public void delete(MemberVO member) {

		String sql  = "delete from p_member ";
			   sql += " where id = ? ";
		
		try(
			Connection conn = new ConnectionFactory().getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, member.getId());
			pstmt.executeUpdate();
		} catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public boolean checkId(String id) {
		
		String sql  = "select id ";
		       sql += "  from p_member ";
		       sql += " where id = ? ";
		try(
			Connection conn = new ConnectionFactory().getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, id);
			
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				return true;
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean checkIdandPassword(MemberVO member) {

		String sql  = "select id, password ";
		       sql += "  from p_member ";
		       sql += " where id = ? and password = ? ";
		try(
			Connection conn = new ConnectionFactory().getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, member.getId());
			pstmt.setString(2, member.getPassword());
			
			ResultSet rs = pstmt.executeQuery();
			if(rs.next())
				return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	
}
