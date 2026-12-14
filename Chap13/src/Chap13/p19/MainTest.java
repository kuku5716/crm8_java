package Chap13.p19;

public class MainTest {

	public static void main(String[] args) {
		// 자식 = 자식 C 객체 생성해서 bcd() 함수 사용
		C c = new C();
		c.bcd();
		
		// 부모 = 자식
		A.B b = new C();
		b.bcd();
		
		// 부모 = 익명(자식) 이너클래스
		A.B b2 = new A.B() {
			
			@Override
			public void bcd() {
				System.out.printf("익명 오버라이딩 bcd함수 \n");
				
			}
		};
		b2.bcd();
	}

}
