package Chap13.p14;

public class MainTest {

	public static void main(String[] args) {
		C c = new C() {
			
			@Override
			public void bcd() {
				System.out.printf("오버라이딩된 자식의 bcd() \n");
			}
			public void cde() {
				System.out.printf("B 객체 멤버함수 cde() \n");
			}
		};
		
		c.bcd();
		// c.cde();  => 자기 자신의 것만 가져올 수 있으므로 실행불가
	}
}
