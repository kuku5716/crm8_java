package exampleTest.chapter04;

import java.util.Scanner;

public class Exam05 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		try {
			System.out.print("정수 입력 : ");
			int num = Integer.parseInt(scan.nextLine());
			String str = "*";
			for (int i = num; i >= 1; i--) {
				System.out.printf("%s \n", str.repeat(i));
			}
		} catch (NumberFormatException e) {
			System.out.println("입력오류");
		}

		scan.close();
	}

}
