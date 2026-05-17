package in.sp.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Address {
	@Value("pune")
	private String city;
	@Value("585419")
	private int pincode;
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "City :"+city+" pincode : "+pincode;
	}
}
