package com.java.lang2;

class Student{
	int sid;
	String name;
	String city;
	
	Student(){
		System.out.println("Default constructor in student");
	}
	
	}
//	public String toString() {
//		return this.getClass().getName()+"@"+Integer.toHexString(HashCode());
//	}
	@Override
	public String toString() {
		return "Student [sid=" + sid + 
				", name=" + name + 
				", city=" + city + "]";
	}
	
}


public class Jtc2 {
	public static void main(String[] args) {
		Student s1 = new Student();
		System.out.println(s1.toString());//toString method call
		
		Student s2=new Student(101,"abcd","noida");
		System.out.println(s2.toString());//toString method call
		
		Student s3 = new Student(102,"xyz","delhi");
		System.out.println(s3);
	}

}
