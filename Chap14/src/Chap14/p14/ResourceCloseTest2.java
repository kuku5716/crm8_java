package Chap14.p14;

import java.io.IOException;
import java.io.InputStreamReader;

public class ResourceCloseTest2 {

	public static void main(String[] args) {
		// try with resource 이용해서 자원반납
		int number = 0;
		try(InputStreamReader isr = new InputStreamReader(System.in)) {
			System.out.print("한 문자 입력 : ");
			number = isr.read();
			System.out.printf("입력값 : %d \n", number);
		} catch (IOException e) {
			System.out.println("입출력 예외 발생");
		} catch (Exception e) {
			System.out.printf("예외 발생 %s \n", e.toString());
		}
		System.out.println("The end");
	}

}
