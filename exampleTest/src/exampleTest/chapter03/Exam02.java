package exampleTest.chapter03;

import java.util.Scanner;

public class Exam02 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int num;
		System.out.print("숫자를 한 개 입력하세요 : ");
		try {
			num = Integer.parseInt(scan.nextLine());			
			if (num >= 0) {
				if (num % 2 == 0) {
					System.out.println("짝수다");
				} else {
					System.out.println("홀수다");				
				}
			} else {
				System.out.println("양수만 입력해주세요");
			}
		} catch (NumberFormatException e) {
			System.out.println("입력값 오류");
		}
		scan.close();
	}

}
