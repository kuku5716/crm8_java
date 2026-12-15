package exampleTest.chapter03;

import java.util.Scanner;

public class Exam03 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.printf("점수를 입력하세요(0~100) : ");

		try {
			int score = Integer.parseInt(scan.nextLine());
			if (score >= 90) {
				System.out.println("A");
			} else if (score >= 80){
				System.out.println("B");
			} else if (score >= 70){
				System.out.println("C");
			} else if (score < 70) {
				System.out.println("F");
			} else {
				System.out.println("점수를 올바르게 입력해주세요");
			}
		} catch (NumberFormatException e) {
			System.out.println("점수를 올바르게 입력해주세요");
		}
		
		scan.close();
	}

}
