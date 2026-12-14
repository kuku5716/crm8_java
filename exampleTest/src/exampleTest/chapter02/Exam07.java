package exampleTest.chapter02;

import java.util.Scanner;

public class Exam07 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.printf("국어 : ");
		int kor = Integer.parseInt(scan.nextLine());
		System.out.printf("영어: ");
		int eng = Integer.parseInt(scan.nextLine());
		System.out.printf("수학 : ");
		int math = Integer.parseInt(scan.nextLine());
		
		int sum = kor + eng + math;
		double avg = sum / 3;
		
		System.out.printf("합계 : %d \n", sum);
		System.out.printf("평균 : %.1f \n", avg);
		
		
		if (kor >= 40 && eng >= 40 && math >= 40 && avg >= 60) {
			System.out.println("합격");
		} else {
			System.out.println("불합격");
		}
		
		scan.close();
	}

}
