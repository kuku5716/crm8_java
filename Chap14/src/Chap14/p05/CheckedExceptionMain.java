package Chap14.p05;

public class CheckedExceptionMain {

	public static void main(String[] args) {
		// Checked Exception : 일반 예외 처리
		System.out.println("출력1");
		try {
			Thread.sleep(3000); // Thread.sleep(1000) = 1초동안 정지
		} catch (InterruptedException e) {
			System.out.println("1초동안 인터럽트 발생");
		}
		System.out.println("출력2");

	}

}
