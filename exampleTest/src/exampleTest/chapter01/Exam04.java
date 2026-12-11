package exampleTest.chapter01;

import java.util.Scanner;

public class Exam04 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.printf("문자열을 입력하세요 : ");
		String str = scan.nextLine();
		
		System.out.printf("첫 번째 문자 : %s \n", str.charAt(0));
		System.out.printf("첫 번째 문자 : %s \n", str.charAt(1));
		System.out.printf("첫 번째 문자 : %s \n", str.charAt(2));

		scan.close();
	}

}
