package com.jtc.lang123;
class Student2{}
public class JTCINDIA2 {
	public static void main(String[] args) {
		Student2 st = new Student2();
		Class cl = st.getClass();
		String name = cl.getName();
		System.out.println(name);
	}
}
