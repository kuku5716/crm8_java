package exampleTest.chapter05;

import java.util.Scanner;

public class Exam04 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		String[] strArray = new String[] {"월", "화","수","목","금","토","일"} ;
		try {
			System.out.print("0 ~ 6 사이의 숫자 입력 : ");
			int num = Integer.parseInt(scan.nextLine());
			System.out.printf("%s ", strArray[num]);
		} catch (Exception e) {
			System.out.println("잘못 입력하셨습니다.");
		}
		scan.close();
	}

}
