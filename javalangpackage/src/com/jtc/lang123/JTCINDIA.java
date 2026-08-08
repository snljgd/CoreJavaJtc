package com.jtc.lang123;
class Student{}
public class JTCINDIA {
	public static void main(String[] args) {
		Student st = new Student();
		Class cl = st.getClass();
		String name = cl.getName();
		System.out.println(cl.getSimpleName());
	}
}
