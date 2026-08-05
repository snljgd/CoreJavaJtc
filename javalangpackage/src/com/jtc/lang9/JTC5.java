package com.jtc.lang9;

class Hai {
}

class Hello extends Hai {
	void show() {
		System.out.println("Hello-Show()");
	}

}

public class JTC5 {
	public static void main(String[] args) {
		Hello h = new Hello();
		h.show();
		Class cls = h.getClass();
		System.out.println(cls.getName());
		System.out.println(cls.getSuperclass());
	}
}
