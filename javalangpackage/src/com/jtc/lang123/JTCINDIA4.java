package com.jtc.lang123;
class Student5{
	@Override
	public int hashCode() {
		return 123456;
		}
}
public class JTCINDIA4 {
	public static void main(String[] args) {
		Student5 st = new Student5();
		System.out.println(st.hashCode());
	}
}
