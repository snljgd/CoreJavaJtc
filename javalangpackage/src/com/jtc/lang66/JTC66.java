package com.jtc.lang66;

class A {
	int x;

	A(int x) {
		this.x = x;
	}

}

class Hai {
	int y;
	A ao;

	Hai(int y, A ao) {
		this.y = y;
		this.ao = ao;
	}
}

class Hello implements Cloneable {
	int z;
	Hai hai;

	Hello(int z, Hai hai) {
		this.z = z;
		this.hai = hai;
	}
	void show() {
		System.out.println(this.z);
		System.out.println(this.hai.y);
		System.out.println(this.hai.ao.x);
	}
	public Object clone() throws CloneNotSupportedException {
//		System.out.println("Hello-clone()");
		Object obj = super.clone();
		return obj;
		
	}
}

public class JTC66 {
	public static void main(String[] args) {
		A ao1 = new A(10);
		//System.out.println(ao1);
		Hai hai1=new Hai(20,ao1);
		Hello h1 = new Hello(30,hai1);
		
		try{
			Hello h2 = (Hello)h1.clone();
			System.out.println(h1==h2);
			System.out.println(h1.hai == h2.hai);
			System.out.println(h1.hai.ao==h2.hai.ao);
		}catch(Exception ex){
			System.out.println("MyError:"+ex);
			
		}
	}

}
