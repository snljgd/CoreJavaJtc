package com.jtc.lang3;



class Employee{
	int empid;
	String name;
	String city;
	long phone;
	
	public Employee() {}
	
	public Employee(int empid, String name, String city,long phone) {
		this.empid=empid;
		this.name=name;
		this.city=city;
		this.phone=phone;
	}
	
	
	public boolean equals(Object o) {
		Employee e=(Employee)o;
		if((e.empid==this.empid)&&(e.name.equals(this.name))&&(e.city.equals(this.city)))
			return true;
			return false;
	}
	
	
	@Override
	public String toString() {
		return "Employee[empid=" +empid +",name= "+ name +",city="+ city +",phone = " + phone +"]";
	}
	
}







public class jtc3 {
	public static void main(String[] args) {
		Employee e1 = new Employee(101,"som","noida",12345);
		System.out.println(e1);
		Employee e2 = new Employee(101,"som","noida",12345);
		System.out.println(e2);
		boolean bn = e2.equals(e1);
		System.out.println(bn);
		
		
	}
}
