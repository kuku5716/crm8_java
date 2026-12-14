package exampleTest.chapter02;

import java.util.Scanner;

public class Exam10 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.printf("A사원의 연봉 : ");
		int salary1 = Integer.parseInt(scan.nextLine());
		System.out.printf("B사원의 연봉 : ");
		int salary2 = Integer.parseInt(scan.nextLine());
		System.out.printf("C사원의 연봉 : ");
		int salary3 = Integer.parseInt(scan.nextLine());
		

		double totalSal1 = salary1 * 1.4;
		double totalSal2 = salary2 * 1.0;
		double totalSal3 = salary3 * 1.15;
			


		
		System.out.printf("A 사원의 연봉/연봉+a : %d/%f \n",salary1, totalSal1);
		a(totalSal1);
		System.out.printf("B 사원의 연봉/연봉+a : %d/%f \n",salary2, totalSal2);
		a(totalSal2);
		System.out.printf("C 사원의 연봉/연봉+a : %d/%f \n",salary3, totalSal3);
		a(totalSal3);
		scan.close();
	}
	public static void a(double A) {
		String b;
		if (A >= 3000) {
			b =  "3000 이상";
		} else {
			b = ("3000 미만");
		}
		System.out.printf("%s \n", b);
	}
}
