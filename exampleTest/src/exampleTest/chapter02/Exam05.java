package exampleTest.chapter02;

import java.util.Scanner;

public class Exam05 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.printf("이름 : ");
		String name = scan.nextLine();
		System.out.printf("학년(숫자만) : ");
		int grade = Integer.parseInt(scan.nextLine());
		System.out.printf("반(숫자만) : ");
		int ban = Integer.parseInt(scan.nextLine());
		System.out.printf("번호(숫자만) : ");
		int no = Integer.parseInt(scan.nextLine());
		System.out.printf("성별(M/F) : ");
		String gender = scan.nextLine(); 
		if (gender.equals("M")) {
			gender = "남학생";
		} else {
			gender = "여학생";			
		}
		
		System.out.printf("성적(소수점 아래 둘째자리까지) : ");
		double score = Double.parseDouble(scan.nextLine());
		
		System.out.printf("%d학년 %d반 %d번 %s %s의 성적은 %.2f이다", grade, ban, no, name, gender, score);
		scan.close();
		

	}

}
