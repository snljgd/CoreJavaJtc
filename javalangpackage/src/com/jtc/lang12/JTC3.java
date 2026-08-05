package com.jtc.lang12;

class Hello{
	int a;
	int b;
	Hello(int a , int b){
		this.a=a;
		this.b=b;
	}
	public String toString() {
		String str="[a="+a+",b="+b+"]";
		return str;
	}
		
}

public class JTC3 {
	
	public static void main(String[] args) {
		Hello h1 = new Hello(10,20);
		System.out.println(h1);
		System.out.println(h1.toString());
		
		Hello h2 = new Hello(33,99);
		System.out.println(h2);
		System.out.println(h2.toString());
	}
}
