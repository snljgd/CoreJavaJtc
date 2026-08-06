package com.jtc.lang55;

class A {
	int x; // instance variable

	A(int x) { // parameterized contructor
		this.x = x;

	}

}

class Hai {
	int y;
	A ao; // HAS-A Relationship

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
		System.out.println("z = " + this.z);
		System.out.println("y = " + this.hai.y);
		System.out.println("x = " + this.hai.ao.x);
		
	}
	@Override
	public Object clone() throws CloneNotSupportedException{
		System.out.println("Clone()method called");
		if (this instanceof Cloneable) {
			A ao = new A(this.hai.ao.x);
			Hai hai1 = new Hai(this.hai.y, ao);
			Hello h = new Hello(this.z,hai1);
			return h;
		}else {
			throw new CloneNotSupportedException(getClass().getName());
		}
		
	}
	

}

public class JTC55 {
	public static void main(String[] args) {
		A ao1 = new A(10);
		Hai hai1 = new Hai(20 , ao1);
		Hello h1 = new Hello(30,hai1);
		try {
			Hello h2 = (Hello) h1.clone();
			System.out.println(h1 == h2);
			h1.show();
			h2.show();
			
		}catch ( Exception ex) {
			System.out.println(ex);
		}
	}

}
