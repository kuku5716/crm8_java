package exampleTest.chapter01;

import java.util.Scanner;

public class Exam01 {

	public static void main(String[] args) {
		// 이름, 성별, 나이, 키를 입력 받아 각각의 값을 변수에 담고 출력하세요.
		// 문자열에서 특정 문자를 추출하고자 할 경우 : charAt(위치) 활용
		Scanner scan = new Scanner(System.in);
		
		System.out.print("이름을 입력하세요 : ");
		String name = scan.nextLine();
		
		System.out.print("성별을 입력하세요 (남/여) : ");
		String gender = scan.nextLine();
		
		System.out.print("나이를 입력하세요 : ");
		String strAge = scan.nextLine();
		int age = Integer.parseInt(strAge);
		
		System.out.print("키를 입력하세요(cm) : ");
		String strHeight = scan.nextLine();
		double height = Double.parseDouble(strHeight);
		
		System.out.printf("-이름: %s \n", name);
		System.out.printf("-성별: %s \n", gender.charAt(0));
		System.out.printf("-나이: %d \n", age);
		System.out.printf("-키: %f \n", height);
		
		System.out.printf("키 %fcm인 %d살 %s자 %s님 반갑습니다^^ ", height, age, gender.charAt(0), name);
		
		scan.close();
		
	}
	
}
