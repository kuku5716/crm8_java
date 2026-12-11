package exampleTest.chapter02;

import java.util.Scanner;

public class Exam03 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.printf("정수 : ");
		String strInt = scan.nextLine();
		int int1 = Integer.parseInt(strInt);
		
		if (int1 % 2 == 1) {
			System.out.printf("홀수다");			
		} else {
			System.out.printf("짝수다");						
		}
		scan.close();
	}
}
