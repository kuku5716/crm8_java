package exampleTest.chapter01;

import java.util.Scanner;

public class Exam05 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.printf("문자 : ");
		String strChar = scan.nextLine();
		char char1 = strChar.charAt(0);
		
		System.out.printf("%s unicode : %d", strChar, (int)char1);
		
		scan.close();
	}

}
