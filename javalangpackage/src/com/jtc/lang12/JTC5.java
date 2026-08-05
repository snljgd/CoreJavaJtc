package com.jtc.lang12;

class Hello{
	int a;
	int b;
	Hello(int a,int b){
		this.a =a;
		this.b =b;
		
	}
	
}
public class JTC5 {
	public static void main(String[] args) {
		Hello h1 = new Hello(54,22);
		Hello h2 = new Hello(54,22);
		Hello h3 = new Hello(10,20);
		System.out.println(h1==h2);
		System.out.println(h1==h3);
		
		boolean b1 = h1.equals(h2);
		System.out.println(b1);
		
		boolean b2 = h1.equals(h3);
		System.out.println(b2);
		
	}

}
