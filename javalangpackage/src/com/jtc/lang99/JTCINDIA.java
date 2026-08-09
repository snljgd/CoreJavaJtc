package com.jtc.lang99;
class Studentq{
	String name;
	Studentq(String name){
		this.name=name;
	}
	public boolean equals(Studentq st) {
		return this.name==st.name;
	}
}
public class JTCINDIA {
		public static void main(String[] args) {
			Studentq s1 = new Studentq("99");
			Studentq s2 = new Studentq("55");
			System.out.println(s1.equals(s2));
		}
}
