package Chap14.p11;

public class MultiExceptionTest {

	public static void main(String[] args) {
		// 두가지 이상의 예외 발생 처리
		
		try {
			System.out.println(3/0);
			int num = Integer.parseInt("20");
		} catch (NumberFormatException | ArithmeticException e) {
			System.out.println("숫자 변환 및 연산 예외 발생");
		} catch (Exception e) {
			System.out.printf("예외처리 발생 %s", e.toString());
		} finally {
			System.out.println("프로그램 종료");
		}
		

	}

}
