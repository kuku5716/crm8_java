package exampleTest.chapter04;

import java.util.Scanner;

public class Exam02 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int num;

		
		try {
			System.out.print("1 이상의 숫자를 입력하세요 : ");
			num = Integer.parseInt(scan.nextLine());
			while (num <= 0) {
				System.out.print("1 이상의 숫자를 입력해주세요 : ");
				num = Integer.parseInt(scan.nextLine());
				continue;
			}
			for (int i = num; i >= 1; i--) {
				System.out.printf("%d ", i);
			}
		} catch (NumberFormatException e) {
			System.out.println("숫자 입력 오류");
		}

		scan.close();
	}

}
