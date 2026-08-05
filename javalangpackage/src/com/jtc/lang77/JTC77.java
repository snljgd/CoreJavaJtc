package com.jtc.lang77;

class Account {
	int accno;
	String atype;
	double bal;

	Account(int accno, String atype, double bal) {
		this.accno = accno;
		this.atype = atype;
		this.bal = bal;
	}

	public boolean equals(Account acc) {
		boolean b = this.accno == acc.accno && this.atype.equals(acc.atype) && this.bal == acc.bal;
		return b;
	}

}
class Customer{
	int cid;
	String cname;
	String email;
	long phone;
	Account account;
	
	Customer(int cid,String cname,String email,long phone,Account account){
		this.cid=cid;
		this.cname=cname;
		this.email=email;
		this.phone=phone;
		this.account=account;
	}
	public boolean equals(Customer cust) {
		boolean b=this.cid==cust.cid && this.cname.equals(cust.cname)&&this.email.equals(cust.email)&&this.phone==cust.phone&&this.account.equals(cust.account);
		return b;
	}
	
}
public class JTC77 {
	public static void main(String[] args) {
		Account acc1 = new Account(99,"SA",35000.0);
		Account acc2 = new Account(99,"SA",35000.0);
		
		Customer cust1 = new Customer(101,"Som","Som@jtc",123,acc1);
		Customer cust2 = new Customer(101,"Som","Som@jtc",123,acc1);
		Customer cust3 = new Customer(102,"Sp","sp@jtc",321,acc2);
		
		boolean  b1 = cust1.equals(cust2);
		System.out.println(b1);
		
		boolean b2 = cust2.equals(cust3);
		System.out.println(b2);
				
	}

}
