package exampleTest.chapter02;

import java.util.Scanner;

public class Exam09 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		
		try {
			System.out.printf("입력1 : ");
			int num1 = Integer.parseInt(scan.nextLine());
			System.out.printf("입력2 : ");
			int num2 = Integer.parseInt(scan.nextLine());
			System.out.printf("입력3 : ");
			int num3 = Integer.parseInt(scan.nextLine());
			if (num1 == num2 && num2 == num3) {
				System.out.println("true");
			} else {
				System.out.println("false");
			}
		} catch (Exception e) {
			System.out.println("정확한 정수 입력");
		}
		
		scan.close();
	}

}
