package exampleTest.chapter02;

import java.util.Scanner;

public class Exam04 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.printf("인원 수 : ");
		int person = Integer.parseInt(scan.nextLine());
		System.out.printf("사탕 개수 : ");
		int candy = Integer.parseInt(scan.nextLine());
		
		int divCandy = candy / person;
		int leftCandy = candy % person;
		
		System.out.printf("1인당 사탕 개수 : %d \n", divCandy);
		System.out.printf("남는 사탕 개수 : %d", leftCandy);
		
		scan.close();
	}

}
