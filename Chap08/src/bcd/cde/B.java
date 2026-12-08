package bcd.cde;

import abc.bcd.A;
public class B extends A {
	public B() {
		A a = new A();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		A a = new A();
		System.out.println(a.toString());
		
		A a2 = new A(34, 44);
		System.out.println(a2.toString());
	}
}
