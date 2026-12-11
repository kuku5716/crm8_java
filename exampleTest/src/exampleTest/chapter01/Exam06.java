package exampleTest.chapter01;

import java.util.Scanner;

public class Exam06 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.printf("국어 : ");
		String strKor = scan.nextLine();
		double kor = Double.parseDouble(strKor);
		System.out.printf("영어 : ");
		String strEng = scan.nextLine();
		double eng = Double.parseDouble(strEng);
		System.out.printf("수학 : ");
		String strMath = scan.nextLine();
		double math = Double.parseDouble(strMath);
		
		int sum = (int) (kor + eng + math);
		int average = (int) (sum / 3);
		
		System.out.printf("총점 : %d \n", sum);
		System.out.printf("평균 : %d \n", average);
		
		scan.close();

	}

}
