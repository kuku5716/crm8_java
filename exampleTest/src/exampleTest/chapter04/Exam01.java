package exampleTest.chapter04;

import java.util.Scanner;

public class Exam01 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.print("1 이상의 숫자를 입력하세요 : ");

		try {
			int num = Integer.parseInt(scan.nextLine());
			
			for (int i = num; i >= 1; i--) {
				System.out.printf("%d ", i);
			}
		} catch (NumberFormatException e) {
			System.out.println("잘못된 숫자 입력");
		}
		scan.close();
	}

}
