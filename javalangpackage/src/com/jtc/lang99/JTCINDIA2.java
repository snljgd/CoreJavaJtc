package com.jtc.lang99;
class Studentr{
	String name;
	Studentr(String name){
		this.name=name;
	}
	public boolean equals(Studentr st) {
		return this.name==st.name;
	}
}
public class JTCINDIA2 {
	public static void main(String[] args) {
		String nm1 = new String("Som");
		String nm2 = new String("Som");
		Studentr s1 = new Studentr(nm1);
		Studentr s2 = new Studentr(nm2);
		System.out.println(s1.equals(s2));
	}
}
