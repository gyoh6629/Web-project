package task.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import task.vo.TaskVO;
import util.ConnectionFactory;

public class TaskDAOImpl implements TaskDAO {

	@Override
	public void save(TaskVO task) {
		
		String sql  = "insert into p_task(task_no, member_id, subject_no, title, content, due_date, is_completed, reg_date) ";
			   sql += "  values(seq_p_task_no.nextval, ?, ?, ?, ?, ?, 'N', SYSDATE) ";
			   
		try(
			Connection conn = new ConnectionFactory().getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, task.getMemberId());
			pstmt.setInt(2, task.getSubjectNo());
			pstmt.setString(3, task.getTitle());
			pstmt.setString(4, task.getContent());
			pstmt.setString(5, task.getDueDate());
			pstmt.executeUpdate();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void delete(TaskVO task) {
		
		String sql  = "delete from p_task ";
		       sql += " where task_no = ? ";
		       
		try(
			Connection conn = new ConnectionFactory().getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setInt(1, task.getTaskNo());
			pstmt.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public void update(TaskVO task) {

		String sql  = "update p_task ";
		       sql += "   set subject_no   = ? ";
		       sql += "      ,title        = ? ";
		       sql += "      ,content      = ? ";
		       sql += "      ,due_date     = ? ";
		       sql += "      ,is_completed = ? ";
		       sql += " where task_no = ? ";
		       
		try(
			Connection conn = new ConnectionFactory().getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setInt(1, task.getSubjectNo());
			pstmt.setString(2, task.getTitle());
			pstmt.setString(3, task.getContent());
			pstmt.setString(4, task.getDueDate());
			pstmt.setString(5, task.getIsCompleted());
			pstmt.setInt(6, task.getTaskNo());
			pstmt.executeUpdate();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	@Override
	public List<TaskVO> findAll(String memberId) {
		
		List<TaskVO> taskList = new ArrayList<TaskVO>();
		
		String sql  = "select m1.task_no, m1.member_id, m1.subject_no, m2.subject_name, m1.title, m1.due_date, m1.is_completed ";
			   sql += "      ,to_char(m1.reg_date, 'YYYY-MM-DD HH24:MI') as reg_date ";
		       sql += "  from p_task m1 ";
		       sql += "       join p_subject m2 on m2.subject_no = m1.subject_no ";
		       sql += " where m1.member_id = ? ";
		       sql += " order by m1.reg_date desc ";
		
		try(
			Connection conn = new ConnectionFactory().getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, memberId);
			
			ResultSet rs = pstmt.executeQuery();
			while(rs.next()) {
				TaskVO task = new TaskVO();
				task.setTaskNo(rs.getInt("task_no"));
				task.setMemberId(rs.getString("member_id"));
				task.setSubjectNo(rs.getInt("subject_no"));
				task.setSubjectName(rs.getString("subject_name"));
				task.setTitle(rs.getString("title"));
				task.setDueDate(rs.getString("due_date"));
				task.setIsCompleted(rs.getString("is_completed"));
				task.setRegDate(rs.getString("reg_date"));
				taskList.add(task);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return taskList;
	}

	@Override
	public List<TaskVO> findBySubject(String memberId, int subjectNo) {
		List<TaskVO> taskList = new ArrayList<TaskVO>();
		
		String sql  = "select m1.task_no, m1.member_id, m1.subject_no, m2.subject_name, m1.title, m1.due_date, m1.is_completed ";
		       sql += "      ,to_char(m1.reg_date, 'YYYY-MM-DD HH24:MI') as reg_date ";
	           sql += "  from p_task m1 ";
	           sql += "       join p_subject m2 on m2.subject_no = m1.subject_no ";
	           sql += " where m1.member_id = ? and m2.subject_no = ? ";
	           sql += " order by m1.reg_date desc ";
		       
	    try(
			Connection conn = new ConnectionFactory().getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setString(1, memberId);
			pstmt.setInt(2, subjectNo);
			
			ResultSet rs = pstmt.executeQuery();
			while(rs.next()) {
				TaskVO result = new TaskVO();
				result.setTaskNo(rs.getInt("task_no"));
				result.setMemberId(rs.getString("member_id"));
				result.setSubjectNo(rs.getInt("subject_no"));
				result.setSubjectName(rs.getString("subject_name"));
				result.setTitle(rs.getString("title"));
				result.setDueDate(rs.getString("due_date"));
				result.setIsCompleted(rs.getString("is_completed"));
				result.setRegDate(rs.getString("reg_date"));
				taskList.add(result);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return taskList;
	}


	@Override
	public TaskVO infoTask(int taskNo) {
		
		String sql  = "select m1.task_no, m1.member_id, m1.subject_no, m2.subject_name, m1.title, m1.content, m1.due_date, m1.is_completed ";
	       	   sql += "      ,to_char(m1.reg_date, 'YYYY-MM-DD HH24:MI') as reg_date ";
	           sql += "  from p_task m1 ";
	           sql += "       join p_subject m2 on m2.subject_no = m1.subject_no ";
	           sql += " where m1.task_no = ? ";
		
       try(
   			Connection conn = new ConnectionFactory().getConnection();
   			PreparedStatement pstmt = conn.prepareStatement(sql);
   		) {
   			pstmt.setInt(1, taskNo);
   			
   			ResultSet rs = pstmt.executeQuery();
   			if(rs.next()) {
   				TaskVO result = new TaskVO();
   				result.setTaskNo(rs.getInt("task_no"));
   				result.setMemberId(rs.getString("member_id"));
   				result.setSubjectNo(rs.getInt("subject_no"));
   				result.setSubjectName(rs.getString("subject_name"));
   				result.setTitle(rs.getString("title"));
   				result.setContent(rs.getString("content"));
   				result.setDueDate(rs.getString("due_date"));
   				result.setIsCompleted(rs.getString("is_completed"));
   				result.setRegDate(rs.getString("reg_date"));
   				return result;
   			}
   		} catch (Exception e) {
   			e.printStackTrace();
   		}
   		return null;
	}

	@Override
	public boolean checkTaskByMember(String memberId) {
		
		String sql  = "select task_no ";
		       sql += "  from p_task ";
		       sql += " where member_id = ? ";
		
		try(
	   		Connection conn = new ConnectionFactory().getConnection();
	   		PreparedStatement pstmt = conn.prepareStatement(sql);
	   	) {
			pstmt.setString(1, memberId);
			
			ResultSet rs = pstmt.executeQuery();
			if(rs.next())
				return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean checkTaskBySubject(int subjectNo) {
		
		String sql  = "select task_no ";
	       sql += "  from p_task ";
	       sql += " where subject_no = ? ";
	
		try(
			Connection conn = new ConnectionFactory().getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql);
		) {
			pstmt.setInt(1, subjectNo);
			
			ResultSet rs = pstmt.executeQuery();
			if(rs.next())
				return true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	
	}
	
}
