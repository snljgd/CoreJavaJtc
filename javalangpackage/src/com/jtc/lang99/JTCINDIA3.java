package com.jtc.lang99;
class Students{
	String name;
	Students(String name){
		this.name=name;
	}
	public boolean equals(Object st) {
		
		return this.name.equals(st.name);
	}
}
public class JTCINDIA3 {
	public static void main(String[] args) {
		String nm1 = new String("Som");
		String nm2 = new String("Som");
		Students s1 = new Students(nm1);
		Students s2 = new Students(nm2);
		System.out.println(s1.equals(s2));
	}
}
