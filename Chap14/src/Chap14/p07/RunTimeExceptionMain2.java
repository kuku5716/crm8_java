package Chap14.p07;

public class RunTimeExceptionMain2 {

	public static void main(String[] args) {
		// RunTimeException : 컴파일할 때는 나타나지 않음
		// 실행할 때 예외 발생
		// 형변환 예외처리
		// 부 = 부(자기 자신 = 자기 자신 객체)

		try {
			// 부 = 자
			A a = new B();
			// 자 = 부
			B b = (B) a;
			System.out.println("형변환 성공");
		} catch (ClassCastException e) {
			System.out.println("형변환 예외 발생");
		} catch (Exception e) {
			System.out.println("예외 발생");

			System.out.println("The end!");
		}
	}
}
