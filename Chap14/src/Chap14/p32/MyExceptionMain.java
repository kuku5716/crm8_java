package Chap14.p32;

public class MyExceptionMain {

	public static void main(String[] args) {
		// A 객체 생성하고 자신이 만든 예외처리방식 활용
		A a = new A(90);
		a.checkScore();
		
		a.setScore(-200);
		a.checkScore();
	}

}
