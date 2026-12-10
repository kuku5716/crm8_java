package Chap10.p18;

public class MainTest2 {

	public static void main(String[] args) {
		// 부모 객체 참조변수 = 자식 객체 저장(업캐스팅)
		// 부모는 모든 자식의 번지를 받을 수 있다
		A a = new B(30, 40);
//		A a = new A();
		
		System.out.println(a.getM());
		
		if (a instanceof B) {
			System.out.println(((B)a).getN());
		} else {
			System.out.println("a 부모 객체에 B 타입 없음");
		}
		
		a.abc();
		if(a instanceof B) {
			((B)a).bcd();
		} else {
			System.out.println("a 부모 객체에 B 타입 없음");
		}

		
		
		
	}

}
