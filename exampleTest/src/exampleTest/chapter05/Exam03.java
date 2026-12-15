package exampleTest.chapter05;

import java.util.Scanner;

public class Exam03 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		try {
			System.out.print("양의 정수 : ");
			int num = Integer.parseInt(scan.nextLine());
			int[] intArray = new int[num];
			for (int i =  0; i < intArray.length; i++) {
				intArray[i] = i + 1;
				System.out.printf("%d ", intArray[i]);
			}
		} catch (NumberFormatException e) {
			System.out.println("입력오류");
		}
		
		scan.close();
	}

}
