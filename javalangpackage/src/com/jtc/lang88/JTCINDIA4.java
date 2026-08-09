package com.jtc.lang88;
class Hello {
	protected Object clone() {
		return this;
	}
}
public class JTCINDIA4 {
	public static void main(String[] args) throws Exception
	{
		Hello h1 = new Hello();
		Object h2 = h1.clone();
		System.out.println(h1==h2);
		
	}
}
