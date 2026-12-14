package Chap14.p07;

public class RunTimeExceptionMain {

	public static void main(String[] args) {
		// RunTimeException : 컴파일할 때는 나타나지 않음
		// 실행할 때 예외 발생
		// ArithmeticException : 연산예외
		try {
			int data = 3 / 0;
			System.out.printf("data = %d \n", data);
		} catch (ArithmeticException e) {
			System.out.println("연산오류 발생");
		} catch (Exception e) {
			System.out.println("예외 발생");
		}
		
		System.out.println("The end!");
	}
}
