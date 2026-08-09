package com.jtc.lang99;
class Student999{
	int sid;
	Student999(int sid){
		this.sid=sid;
	}
	public boolean equals(Student999 st) {
		return this.sid==st.sid;
	}
	
}
public class JTC999 {
	public static void main(String[] args) {
		Student999 s1 = new Student999(44);
		Student999 s2 = new Student999(44);
		System.out.println(s1.equals(s2));
		
	}
}
