package Entity;

public class GuestEntity {
	private int id;
	private String fname;
	private String lname;
	private String email;
	private int phoneNumber;
	private String address;
	private int discount;
	
	public GuestEntity(int id, String fname, String lname, String email, int phoneNumber, String address, int discount) {
		this.id = id;
		this.fname = fname;
		this.lname = lname;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.address = address;
		this.discount = discount;
		
	}
	
	public GuestEntity() {}
	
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
	
	public String getAddress() {
		return address;
	}
	
	public int getDiscount() {
		return discount;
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
	
	public void setAddress(String address) {
		this.address = address;
	}
	
	public void setDiscount(int discount) {
		this.discount = discount;
	}

	@Override
	public String toString() {
		return "GuestEntity [id=" + id + ", fname=" + fname + ", lname=" + lname + ", email=" + email + ", phoneNumber="
				+ phoneNumber + ", address=" + address + ", discount=" + discount + "]";
	}
	
	
}

