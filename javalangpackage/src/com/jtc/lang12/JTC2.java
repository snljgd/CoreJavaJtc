package com.jtc.lang12;

class Hello{
	int a;
	int b;
	Hello(int a ,int b){
		this.a =a;
		this.b =b;
	}
	
	
}
public class JTC2 {
		public static void main(String[] args) {
			Hello h1=null;
			System.out.println(h1);
			Hello h2 = new Hello(10,20);
			System.out.println(h2.hashCode());
			System.out.println(h2);
			System.out.println(h2.toString());
		}
	
	
}
