package in.sp.beans;

public class Address {
	private String city;
	private int pincode;
	private int houseno;
	public void setCity(String city) {
		this.city = city;
	}
	public void setPincode(int pincode) {
		this.pincode = pincode;
	}
	public void setHouseno(int houseno) {
		this.houseno = houseno;
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "City :"+city +"Pincode : "+ pincode +" "+houseno;
	}
}
