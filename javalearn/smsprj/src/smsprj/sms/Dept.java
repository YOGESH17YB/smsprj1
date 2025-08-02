package smsprj.sms;

public class Dept {
	private int deptId;
	private String DeptName;
	public Dept(int deptId, String deptName) {
		super();
		this.deptId = deptId;
		DeptName = deptName;
	}
	@Override
	public String toString() {
		return "Dept [deptId=" + deptId + ", DeptName=" + DeptName + "]";
	}
	public int getDeptId() {
		return deptId;
	}
	public String getDeptName() {
		return DeptName;
	}

}
