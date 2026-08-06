package com.jtc.lang55;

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
	public Object clone() throws CloneNotSupportedException{
		System.out.println("Hello-clone()");
		if(this instanceof Cloneable) {
			A ao1 = new A(this.hai.ao.x);
			Hai hai = new Hai(this.hai.y,ao1);
			Hello h = new Hello(this.z,hai);
			return h;
			
			
		}else {throw new CloneNotSupportedException(getClass().getName());
		}
	}
}

public class JTC55 {
	public static void main(String[] args) {
		A ao1=new A(10);
		Hai hai1 = new Hai(20,ao1);
		Hello h1 = new Hello (30,hai1);
		
		try {
			Hello h2 = (Hello)h1.clone();
			System.out.println(h1==h2);
			
		}catch(Exception ex){
			System.out.println("MyError:"+ex);
		}
		
		
	}

}
