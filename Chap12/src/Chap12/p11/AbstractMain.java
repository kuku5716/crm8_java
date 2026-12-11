package Chap12.p11;

public class AbstractMain {

	public static void main(String[] args) {
		// 원래는 B 클래스를 설계하고, A 상속 후 구현을 통해 객체 생성
		B b = new B();
		// 추상클래스는 절대로 스스로 객체 생성이 불가
		// A a = new A();

		// 부모객체참조변수 = 자식객체번지
		A a = new B();
		a.abc(); // 부모가 아닌 자식에서 불러옴

		// 부모객체잠조변수 = 자식(익명)객체번지
		A a2 = new A() {
			@Override
			public void abc() {
				System.out.printf("추상 메소드를 구현한 익명 abc()함수 \n");

			}
		};

		a2.abc();
	}
}
