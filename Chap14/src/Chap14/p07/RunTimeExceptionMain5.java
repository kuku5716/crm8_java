package Chap14.p07;


public class RunTimeExceptionMain5 {

	public static void main(String[] args) {
		// RunTimeException : 컴파일할 때는 나타나지 않음
		// 실행할 때 예외 발생
		
		String str = null;
		
		try {
			System.out.printf("str 2번째 위치 값 = %c \n", str.charAt(1));			
		} catch (NullPointerException e) {
			System.out.println("Null 예외 발생");
		} catch (Exception e) {
			System.out.println("예외 발생");
		}
		System.out.println("The end!");

	}
}
