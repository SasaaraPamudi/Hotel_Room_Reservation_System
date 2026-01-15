package DTO;

public class EmployeeDTO {
	private int id;
	private String fname;
	private String lname;
	private String email;
	private int phoneNumber;
	private Double salary;
	private String Job;
	
	public EmployeeDTO(int id, String fname, String lname, String email, int phoneNumber, Double salary, String Job) {
		this.id = id;
		this.fname = fname;
		this.lname = lname;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.salary = salary;
		this.Job = Job;
	}
	
	public EmployeeDTO() {
		
	}
	
	public int getId() {
		return id;
	}
	
	public String getfName() {
		return fname;
	}
	
	public String getlName() {
		return lname;
	}
	
	public String getEmail() {
		return email;
	}
	
	public int getPhoneNumber() {
		return phoneNumber;
	}
	
	public double getSalary() {
		return salary;
	}
	
	public String getJob() {
		return Job;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public void setFname(String fname) {
		this.fname = fname;
	}
	
	public void setLanem(String lname) {
		this.lname = lname;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	public void setPhoneNumber(int phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	public void setJob(String Job) {
		this.Job = Job;
	}

	@Override
	public String toString() {
		return "EmployeeDTO [id=" + id + ", fname=" + fname + ", lname=" + lname + ", email=" + email + ", phoneNumber="
				+ phoneNumber + ", salary=" + salary + ", Job=" + Job + "]";
	}
	
	

}


