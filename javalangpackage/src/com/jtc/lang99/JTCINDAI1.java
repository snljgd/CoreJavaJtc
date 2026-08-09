package com.jtc.lang99;
class Studentp{
	String name;
	Studentp(String name){
		this.name=name;
	}
	public boolean equals(Studentp st) {
		return this.name==st.name;
	}
}

public class JTCINDAI1 {
	public static void main(String[] args) {
		String nm1 = new String("Som");
		String nm2 = new String("Som");
		Studentp s1 = new Studentp(nm1);
		Studentp s2 = new Studentp(nm2);
		System.out.println(s1.equals(s2));
		
	}
}
