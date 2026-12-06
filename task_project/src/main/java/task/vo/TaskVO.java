package task.vo;

public class TaskVO {

	private int taskNo;
	private String memberId;
	private int subjectNo;
	private String subjectName;
	private String title;
	private String content;
	private String dueDate;
	private String isCompleted;
	private String regDate;
	
	public TaskVO() {
	}
	public TaskVO(int taskNo, String memberId, int subjectNo, String title, String subjectName, String content,
			String dueDate, String regDate, String isCompleted) {
		super();
		this.taskNo = taskNo;
		this.memberId = memberId;
		this.subjectNo = subjectNo;
		this.title = title;
		this.subjectName = subjectName;
		this.content = content;
		this.dueDate = dueDate;
		this.regDate = regDate;
		this.isCompleted = isCompleted;
	}

	public int getTaskNo() {
		return taskNo;
	}

	public void setTaskNo(int taskNo) {
		this.taskNo = taskNo;
	}

	public String getMemberId() {
		return memberId;
	}

	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}

	public int getSubjectNo() {
		return subjectNo;
	}

	public void setSubjectNo(int subjectNo) {
		this.subjectNo = subjectNo;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getSubjectName() {
		return subjectName;
	}

	public void setSubjectName(String subjectName) {
		this.subjectName = subjectName;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getDueDate() {
		return dueDate;
	}

	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}

	public String getRegDate() {
		return regDate;
	}

	public void setRegDate(String regDate) {
		this.regDate = regDate;
	}

	public String getIsCompleted() {
		return isCompleted;
	}

	public void setIsCompleted(String isCompleted) {
		this.isCompleted = isCompleted;
	}
	
	
}
