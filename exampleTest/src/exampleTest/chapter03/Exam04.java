package exampleTest.chapter03;

import java.util.Scanner;

public class Exam04 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("피연산자1 입력 : ");
		int num1 = Integer.parseInt(scan.nextLine());
		System.out.println("피연산자2 입력 : ");
		
		int num2 = Integer.parseInt(scan.nextLine());
		if (!(num1 > 0 && num2 > 0)) {
			System.out.println("프로그램 종료");
			scan.close();
			return;
		}
		System.out.println("연산자 입력 (+, -, *, /, %) : ");
		String cal = scan.nextLine();

			int result = 0;
			switch (cal) {
				case "+": 
					result = num1 + num2;
					break;
				case "-": 
					result = num1 - num2;
					break;
				case "*": 
					result = num1 * num2;
					break;
				case "/": 
					result = num1 / num2;
					break;
				case "%": 
					result = num1 % num2;
					break;
			default:
				System.out.println("잘못 입력하였습니다. 프로그램을 종료합니다.");
				break;
			}
			if (result != 0) {
			System.out.printf("%d %s %d = %d", num1, cal, num2, result);
			}
		
		
		scan.close();
	}

}
