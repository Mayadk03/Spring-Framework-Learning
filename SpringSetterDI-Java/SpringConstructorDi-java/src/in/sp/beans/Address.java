package in.sp.beans;

public class Address {
	private String  city;
	private int houseno;
	private int pincode;
	public Address(String city, int houseno, int pincode) {
		super();
		this.city = city;
		this.houseno = houseno;
		this.pincode = pincode;
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return city+" "+houseno+" "+pincode;
	}
}
