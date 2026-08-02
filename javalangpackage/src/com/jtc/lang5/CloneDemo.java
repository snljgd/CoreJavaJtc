package com.jtc.lang5;

class Address{
	String city;  // city variable
	Address(String city){
		this.city = city; // Constructor value store in object
	}	
}

class Student implements Cloneable{
	int id;		// Student id
	Address address; // Reference object 
	Student(int id , Address address){
		this.id = id;
		this.address=address;
	}
	
	// show method 
	void show() {
		System.out.println("Id:=" + id);
		System.out.println("City:=" +address.city);
	}
	
	//Clone method
	public Student MyClone() {
		Student s = null;
		try {
			s = (Student)this.clone();
		}catch(CloneNotSupportedException e) {
			System.out.println(e);
		}
		return s;
	}
}

public class CloneDemo {
	public static void main(String[] args) {
		Address a1 = new Address("Jaipur");
		
		Student s1 = new Student(101,a1);
		
		Student s2 = s1.MyClone();
		
		s2.address.city = "Delhi";
		
		s1.show();
		s2.show();
	}

}
