package subject.vo;

public class SubjectVO {

	private int subjectNo;
	private String memberId;
	private String subjectName;
	
	public SubjectVO() {
	}
	public SubjectVO(int subjectNo, String memberId, String subjectName) {
		super();
		this.subjectNo = subjectNo;
		this.memberId = memberId;
		this.subjectName = subjectName;
	}
	
	public int getSubjectNo() {
		return subjectNo;
	}
	public void setSubjectNo(int subjectNo) {
		this.subjectNo = subjectNo;
	}
	public String getMemberId() {
		return memberId;
	}
	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}
	public String getSubjectName() {
		return subjectName;
	}
	public void setSubjectName(String subjectName) {
		this.subjectName = subjectName;
	}
	
}
