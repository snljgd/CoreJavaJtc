package com.jtc.lang12;

class Hello{
	int a;
	int b;
	Hello(int a,int b){
		this.a=a;
		this.b=b;
	}
	public boolean equals(Object obj) {
		
		Hello h=(Hello)obj;
		if (this.a==h.a && this.b==h.b) {
		return true;
		}
		return false;
	}
	
}
	class JTC6 {
	public static void main(String[] args) {
		Hello h1 = new Hello(55,99);
		Hello h2 = new Hello(55,99);
		Hello h3 = new Hello(10,30);
		System.out.println(h1==h2);
		System.out.println(h1==h3);
		
		boolean b1 = h1.equals(h2);
		System.out.println(b1);
		
		boolean b2 = h1.equals(h3);
		System.out.println(b2);
	}
}
