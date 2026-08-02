package com.jtc.lang4;
class A{
	int p;
	A(int p){
		this.p=p;
	}
}
class B{
	int q;
	A a1;
	B(int q,A a1){
		this.q=q;
		this.a1=a1;
	}
}
class C{
	int r;
	B b1;
	C(int r,B b1){
		this.r=r;
		this.b1=b1;
	}
}
class Hello implements Cloneable{
	int x;
	C c1;
	Hello(int x,C c1){
		System.out.println("show in Hello");
		this.x = x;
		this.c1=c1;
	}
	void show() {
		System.out.println("show in Hello");
		System.out.println(x);
		System.out.println(c1.r);
		System.out.println(c1.b1.q);
		System.out.println(c1.b1.a1.p);
	}
	public Hello myClone() {
		Hello h1 = null;
		try {
			h1=(Hello)this.clone();
		}catch (CloneNotSupportedException e) {
			System.out.println("this class is not ready for cloning" + e);
		}
		return h1;
	}
}
public class clon {
	public static void main(String[] args) {
		A a1 = new A(66);
		B b1 = new B(33,a1);
		C c1 = new C(88,b1);
		Hello h1 = new Hello(99,c1);
		Hello h2 = h1.myClone();
		h1.show();
		h2.show();
	}
}
