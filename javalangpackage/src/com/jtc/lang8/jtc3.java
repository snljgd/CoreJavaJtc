package com.jtc.lang8;

public class jtc3 {
	public static void main(String[] args) {
		Employee emp1 = new Employee(88, "Manisha");
		emp1.showClone();
		System.out.println("\n----------");
		LoginInfo log = new LoginInfo(101, "somsree", "Jtcindia");
		Address ad = new Address("c-29", "Noida", 201301);
		Student st = new Student(999 , "SomPraksh",6526668,ad,log);
		System.out.println(st);
		Student stud = (Student) st.clone();
		System.out.println("\n*** After Cloning the Object***");
		System.out.println(st==stud);
		System.out.println(st.studAdd==stud.studAdd);
		System.out.println(st.login==stud.login);
		System.out.println(st);
		System.out.println(stud);
		System.out.println("\n===MODIFYING THE DATA ====");
		stud.sid = 90909;
		stud.name="Manisha";
		stud.phone = 745896;
		stud.studAdd.street = "DELHI";
		stud.login.uname = "JTCCuser";
		System.out.println(st);
		System.out.println(stud);

	}
}


	class Student implements Cloneable{
		int sid;
		String name;
		long phone;
		Address studAdd;
		LoginInfo login;
		public Student(int sid, String name, long phone, Address studAdd, LoginInfo login) {
			super();
			this.sid = sid;
			this.name = name;
			this.phone = phone;
			this.studAdd = studAdd;
			this.login = login;
		}
		@Override
		public String toString() {
			return "Student [sid=" + sid + ", name=" + name + ", phone=" + phone + ", studAdd=" + studAdd + ", login="
					+ login + "]";
		}
		public Object clone() throws CloneNotSupportedException{
			Object obj = null;
			if (this instanceof Cloneable) {
				Address ad = new Address(this.studAdd.aid,this.studAdd.street,this.studAdd.pin);
				LoginInfo info= new LoginInfo(this.login.loginId,this.login.uname,this.login.pwd);
				obj = new Student(this.sid,this.name,this.phone,ad,info);
			} else {
				throw new CloneNotSupportedException(this.getClass().getName());
			}
			return obj;
		}
	}
// Employee Class
class Employee implements Cloneable {
	int eid;
	String name;

	public Employee(int eid, String name) {
		this.eid = eid;
		this.name = name;
		System.out.println("--Employee(int,String)--");
	}

	public String toString() {
		return eid + "\t" + name;
	}

	void showClone() throws CloneNotSupportedException {
		Employee ep = (Employee) clone();
		System.out.println("this\t\t:" + this);
		System.out.println("Cloned Obj\t:" + ep);
		System.out.println(this == ep);
	}
}

// Address Class 
class Address {
	String aid;
	String street;
	int pin;

	public Address(String aid, String street, int pin) {
		super();
		this.aid = aid;
		this.street = street;
		this.pin = pin;
	}

	@Override
	public String toString() {
		return "Address [aid=" + aid + ", street=" + street + ", pin=" + pin + "]";
	}

}

// LoginInfo Class
class LoginInfo {
	int loginId;
	String uname;
	String pwd;

	public LoginInfo(int loginId, String uname, String pwd) {
		super();
		this.loginId = loginId;
		this.uname = uname;
		this.pwd = pwd;
	}

	@Override
	public String toString() {
		return "LoginInfo [loginId=" + loginId + ", uname=" + uname + ", pwd=" + pwd + "]";
	}

}