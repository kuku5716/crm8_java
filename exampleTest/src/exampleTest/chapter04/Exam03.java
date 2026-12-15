package exampleTest.chapter04;

import java.util.Scanner;

public class Exam03 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int num1, num2;
		int i = 0;
		int j = 0;

		try {
			System.out.print("첫번째 숫자 : ");
			num1 = Integer.parseInt(scan.nextLine());
			System.out.print("두번째 숫자 : ");
			num2 = Integer.parseInt(scan.nextLine());
			if (num1 <= 0 || num2 <= 0) {
				System.out.print("1 이상의 숫자를 입력해주세요 ");
			} else if (num1 > num2) {
				i = num2; 
				j = num1;
			} else if (num2 > num1) {
				i = num1; 
				j = num2;
			} else if (num1 == num2){
				System.out.println("두 값이 같습니다");
			}
			for (; i <= j; i++) {
				if (i != 0) {
					System.out.printf("%d ", i);					
				}
			}
		} catch (NumberFormatException e) {
			System.out.println("숫자 입력 오류");
		}

		scan.close();
	}

}
