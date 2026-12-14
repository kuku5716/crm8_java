package Chap14.p07;


public class RunTimeExceptionMain4 {

	public static void main(String[] args) {
		// RunTimeException : 컴파일할 때는 나타나지 않음
		// 실행할 때 예외 발생
		String data = "10!";
		try {
			int num = Integer.parseInt(data);
			System.out.printf("data = %s, num = %d \n", data, num);
		} catch (NumberFormatException e) {
			System.out.printf("형변환 예외 발생 \n 예외발생내용 : %s \n", e.toString());			
		} catch (Exception e) {
			System.out.printf("예외 발생 %s \n", e.toString());						
		}
		System.out.println("The end!");

	}
}
