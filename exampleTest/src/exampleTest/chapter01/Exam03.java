package exampleTest.chapter01;

import java.util.Scanner;

public class Exam03 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.printf("가로 : ");
		String strWidth = scan.nextLine();
		double width = Double.parseDouble(strWidth);
		
		System.out.printf("세로 : ");
		String strHeight = scan.nextLine();
		double height = Double.parseDouble(strHeight);
		
		double area = width * height;
		double perimeter = (width + height) * 2;
		
		System.out.printf("면적 : %.2f ", area);
		System.out.printf("둘레 : %.2f ", perimeter);

		scan.close();
		
	}

}
