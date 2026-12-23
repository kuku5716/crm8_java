package exampleTest.chapter07_3.view;

import java.util.List;
import java.util.Scanner;

import exampleTest.chapter07_3.Student;
import exampleTest.chapter07_3.controller.StudentController;

public class StudentView {
	// 인멤
	private StudentController sc;
	private Scanner scan;
	// 디생, 매생, 통합
	public StudentView() {
		sc = new StudentController();
		scan = new Scanner(System.in);
	}

	// 겟터, 셋터
	public StudentController getSc() {
		return sc;
	}
	public void setSc(StudentController sc) {
		this.sc = sc;
	}
	
	//화면출력
	public void studentMenu() {
		boolean exitFlag = false;
		while (!exitFlag) {
			System.out.printf("1. 학생 정보 출력, 2. 학생 성적 출력, 3. 성적 결과 출력, 4. 학생 정보 로드, 5. 학생 정보 검색, 6. 종료\n");
			System.out.print(">>");
			int no = Integer.parseInt(scan.nextLine());
			switch (no) {
			case 1:
				System.out.printf("1. 학생 정보 출력 \n");
				studentInfoPrint();
				break;
			case 2:
				System.out.printf("2. 학생 성적 출력 \n");
				studentScorePrint();
				break;
			case 3:
				System.out.printf("3. 성적 결과 출력 \n");
				studentPassPrint();
				break;
			case 4:
				System.out.printf("4. 학생 정보 로드 \n");
				sc.studentLoad();
				break;
			case 5:
				System.out.printf("5. 학생 정보 검색 \n");
				studentFind();
				break;
			case 6:
				System.out.printf("6. 종료 \n");
				exitFlag = true;
				scan.close();
				break;

			default:
				System.out.printf("재입력 요청 \n");
				break;
			}
		
		}
	}
	

	// 1. 학생 정보 출력 
	public void studentInfoPrint() {
		List<Student> ls = sc.getLs();
		for (Student student : ls) {
			System.out.printf("%s", student);
		}
	}
	// 2. 학생 성적 출력
	public void studentScorePrint() {
		double[] totalAvg = sc.studentScorePrint();
		System.out.printf("학생 성적 총점 : %d\n", (int)totalAvg[0]);
		System.out.printf("학생 성적 평균 : %.2f\n", totalAvg[1]);
		
	}
	// 3. 성적 결과 출력
	public void studentPassPrint() {
		String[] passArr = sc.studentPassPrint();
		for (String string : passArr) {
			System.out.printf("%s \n", string);
		}
	}
	// 5. 학생 정보 검색
	public void studentFind() {
		System.out.printf("검색할 학생 이름 >>");
		String name = scan.nextLine();
		List<Student> findStudent = sc.studentFind(name);
		if (findStudent.size() <= 0 ) {
			System.out.printf("%s님은 찾을 수 없음\n",name);
			return;
		}
		for (Student student : findStudent) {
			System.out.printf("%s\n", student);
		}
	}
}
