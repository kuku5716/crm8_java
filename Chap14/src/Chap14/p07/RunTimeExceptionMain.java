package Chap14.p07;

import java.util.Scanner;

public class RunTimeExceptionMain {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		// RunTimeException : 컴파일할 때는 나타나지 않음
		// 실행할 때 예외 발생
		// ArithmeticException : 연산예외
		try {
			int data = 3 / 0;
			System.out.printf("data = %d \n", data);
		} catch (ArithmeticException e) {
			System.out.println("연산예외 발생");
		} catch (Exception e) {
			System.out.println("예외 발생");
		} finally {
			if (scan != null) {
				scan.close();
			}
			System.out.println("예외 상관없이 무조건 실행");
		}
		
		System.out.println("The end!");
	}
}
