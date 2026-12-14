package exampleTest.chapter02;

import java.util.Scanner;

public class Exam08 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.printf("주민번호를 입력하세요(- 포함) : ");
		String num = scan.nextLine();
		
		try {
			char num8 = num.charAt(7);
			if(num8 == '1' || num8 == '3') {
				System.out.println("남자");
			} else {
				System.out.println("여자");
			}	
		} catch (Exception e) {
			System.out.println("정확한 주민번호 입력");
		}
	
		scan.close();
	}

}
