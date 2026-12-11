package exampleTest.chapter01;

import java.util.Scanner;

public class Exam02 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.print("첫 번째 정수 : \n");
		String strNo1 = scan.nextLine();
		int no1 = Integer.parseInt(strNo1);
		System.out.print("두 번째 정수 : \n");
		String strNo2 = scan.nextLine();
		int no2 = Integer.parseInt(strNo2);
		
		int sum = no1 + no2;
		int minus = no1 - no2;
		int times = no1 * no2;
		int divide = no1 / no2;
		int mod = no1 % no2;
		
		System.out.printf("더하기 결과 : %d \n", sum);
		System.out.printf("빼기 결과 : %d \n", minus);
		System.out.printf("곱하기 결과 : %d \n", times);
		System.out.printf("나누기 몫 결과 : %d \n", divide);
		System.out.printf("나누기 나머지 결과 : %d", mod);
		
		scan.close();
		
	}

}
