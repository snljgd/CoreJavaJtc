package com.jtc.lang99;
class Student0{
	String name;
	Student0(String name){
		this.name=name;
	}
	public boolean equals (Student0 st) {
		return this.name == st.name;
	}
	
}
public class JTCCLASS9 {
	public static void main(String[] args) {
		Student0 s1 = new Student0("SOM");
		Student0 s2 = new Student0("SOM");
		System.out.println(s1.equals(s2));
	}
}
