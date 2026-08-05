package com.jtc.lang11;

class Hello {
	int a;

	Hello(int a) {
		this.a = a;
	}
	void show() {
		System.out.println("Hello-show"+a);
	}
	public int hashCode() {
		
		return a;
	}
	
}

public class JTC7 {
	public static void main(String[] args) {
		Hello h1= new Hello(100);
		h1.show();
		
		int x = h1.hashCode();
		System.out.println(x);
		
		Hello h2 = new Hello(200);
		h2.show();
		
		int y = h2.hashCode();
		System.out.println(y);
	}

}
