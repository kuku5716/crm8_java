package exampleTest.chapter02;

import java.util.Scanner;

public class Exam06 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.printf("나이 : ");
		int age = Integer.parseInt(scan.nextLine());
		
		if (age <= 13) {
			System.out.println("어린이");
		} else if (age <= 19) {
			System.out.println("청소년");
		} else {
			System.out.println("성인");
		}

		scan.close();
		

	}

}
