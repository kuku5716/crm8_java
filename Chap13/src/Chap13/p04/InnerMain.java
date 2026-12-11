package Chap13.p04;

public class InnerMain {

	public static void main(String[] args) {
		// A 클래스 안에 있는 InnerA 클래스(인스턴스 멤버 클래스) 사용
		// 1. outer class 객체 먼저 생성
		A a = new A(10);
		// 2. outer class 객체를 이용해서 inner class 객체 생성
		A.InnerA innera = a.new InnerA();
		innera.bcd();
//		System.out.printf("%s \n", innera);
//		System.out.printf("%d \n", A.InnerA.innerStaticA);
	}

}
