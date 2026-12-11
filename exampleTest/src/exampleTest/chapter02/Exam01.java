package exampleTest.chapter02;

import java.util.Scanner;

public class Exam01 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.printf("정수 : ");
		String strno = scan.nextLine();
		int no = Integer.parseInt(strno);
		
		if (no >= 0) {
			System.out.println("양수다");
		} else {
			System.out.println("양수가 아니다");
		}
		
		scan.close();
	}
}
