package com.jtc.lang;



class hello{
	
	
}

class hai extends hello{
	
	
}

public class jtc1 {

	public static void main(String[] args) {
		System.out.println("Hello in Jtc");
		System.out.println("welcome jtc");
		hello h1 = new hello();
		hello h2 = new hai();
		hello h3 = null;
		Class cls = h1.getClass();
		System.out.println(cls);
		System.out.println(cls.toString());
		
		String cname = cls.getName();
		System.out.println(cname);
		
		
	}
}
