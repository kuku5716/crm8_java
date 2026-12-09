package Chap10.p16;

public class MainTest {

	public static void main(String[] args) {
		// 부모는 모든 자식의 번지를 받음
		// 자식은 모든 부모의 번지를 받을 수 없음
		A a1 = new A();
		A a2 = new B();
		A a3 = new C();
		B b1 = new C();
		
		// 자식은 모든 부모의 번지를 받을 수 없지만 다운캐스팅이 가능하면 받을 수 있게 됨
		A a4 = new B();
		B b2 = (B)a4;
	}

}
