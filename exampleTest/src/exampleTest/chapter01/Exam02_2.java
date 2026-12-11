package exampleTest.chapter01;

import java.util.Scanner;

public class Exam02_2 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.printf("가로 : ");
		double width = Double.parseDouble(scan.nextLine());
		System.out.printf("세로 : ");
		double height= Double.parseDouble(scan.nextLine());
		
		Rectangle rect = new Rectangle();
		rect.setWidth(width);
		rect.setHeight(height);
		
		System.out.printf("면적 : %.2f \n", rect.calArea());
		System.out.printf("둘레 : %.2f \n", rect.calPerimeter());
		
		scan.close();
	}

}
