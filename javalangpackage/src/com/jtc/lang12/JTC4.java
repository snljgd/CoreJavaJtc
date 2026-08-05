package com.jtc.lang12;

class Customer{
	int cid;
	String cname;
	String email;
	long phone;
	
	Customer(){}
	Customer(int cid, String cname, String email, long phone) {
		
		this.cid = cid;
		this.cname = cname;
		this.email = email;
		this.phone = phone;
	}
	


@Override
	public String toString() {
		return "Customer [cid=" + cid + ", cname=" + cname + ", email=" + email + ", phone=" + phone + "]";
	}
}


public class JTC4 {
	public static void main(String[] args) {
		Customer cust1 = new Customer();
		System.out.println(cust1);
		
		Customer cust2 = new Customer(101,"Som","som@jtc",12345);
		System.out.println(cust2);
	}
}
