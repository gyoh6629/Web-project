package subject.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import subject.vo.SubjectVO;
import util.ConnectionFactory;

public class SubjectDAOImpl implements SubjectDAO {

	@Override
	public void save(SubjectVO subject) {
		
		String sql  = "insert into p_subject(subject_no, member_id, subject_name) ";
		       sql += "  values(seq_p_subject_no.nextval, ?, ?) ";
		
		try(
			Connection conn = new ConnectionFactory().getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, subject.getMemberId());
			pstmt.setString(2, subject.getSubjectName());
			pstmt.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public boolean delete(int subjectNo) {
		
		String sql  = "delete from p_subject ";
		       sql += " where subject_no = ? ";
		     
		try(
			Connection conn = new ConnectionFactory().getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setInt(1, subjectNo);
			pstmt.executeUpdate();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}

	}
	
	@Override
	public boolean update(SubjectVO subject) {
		
		String sql  = "update p_subject ";
		       sql += "   set subject_name = ? ";
		       sql += " where subject_no = ? ";
		       
		try(
			Connection conn = new ConnectionFactory().getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, subject.getSubjectName());
			pstmt.setInt(2, subject.getSubjectNo());
			pstmt.executeUpdate();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		
	}
	
	@Override
	public boolean checkName(SubjectVO subject) {
		
		String sql  = "select subject_no ";
		       sql += "  from p_subject ";
		       sql += " where member_id = ? and subject_name = ? ";
		       
		try(
			Connection conn = new ConnectionFactory().getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, subject.getMemberId());
			pstmt.setString(2, subject.getSubjectName());
			
			ResultSet rs = pstmt.executeQuery();
			if(rs.next())
				return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public List<SubjectVO> findAll(String memberId) {
		
		List<SubjectVO> subjectList = new ArrayList<SubjectVO>();
		
		String sql  = "select subject_no, member_id, subject_name ";
		       sql += "  from p_subject ";
		       sql += " where member_id = ? ";
		       sql += " order by subject_no ";
		
		try(
			Connection conn = new ConnectionFactory().getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, memberId);
			ResultSet rs = pstmt.executeQuery();
			
			while(rs.next()) {
				SubjectVO result = new SubjectVO();
				result.setSubjectNo(rs.getInt("subject_no"));
				result.setSubjectName(rs.getString("subject_name"));
				subjectList.add(result);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return subjectList;
	}
	
	public String findByNo(int subjectNo) {
		
		String sql  = "select subject_name ";
		       sql += "  from p_subject ";
		       sql += " where subject_no = ? ";
		       
        try(
			Connection conn = new ConnectionFactory().getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql);
    	) {
   	 		pstmt.setInt(1, subjectNo);
   	 		ResultSet rs = pstmt.executeQuery();
   	 		
   	 		return rs.getString("subject_name");
   		} catch (Exception e) {
    		e.printStackTrace();
    		return null;
   		}
	}

}
