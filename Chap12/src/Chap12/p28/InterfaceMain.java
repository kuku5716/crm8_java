package Chap12.p28;

public class InterfaceMain {

	public static void main(String[] args) {
		// C 객체를 만들고 추상메소드를 콜
		C c = new C();
		c.abc();
		c.append();

		A a = c;
		a.append();
		
		// A 인터페이스의 정적 메소드를 콜
		A.staticAbc();
	}
}
