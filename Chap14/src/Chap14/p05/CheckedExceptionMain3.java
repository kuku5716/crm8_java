package Chap14.p05;

import java.io.IOException;
import java.io.InputStreamReader;

public class CheckedExceptionMain3 {

	public static void main(String[] args) {
		//IOException : 입출력 시 예외 발생
		InputStreamReader isr = new InputStreamReader(System.in);
		try {
			System.out.print("데이터 입력 : ");
			int data = isr.read();
			System.out.printf("data = %d \n", data);
		} catch (IOException e) {
			System.out.println("입력에 문제 발생");
		}
		System.out.println("The end!");
	}

}
