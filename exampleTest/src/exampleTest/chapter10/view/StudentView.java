package exampleTest.chapter10.view;

import java.util.List;
import java.util.Scanner;

import exampleTest.chapter10.controller.StudentController;
import exampleTest.chapter10.model.Student;


public class StudentView {
	private StudentController sc;
	private Scanner scan;
	
	
	public StudentView() {
		this.sc = new StudentController();
		this.scan = new Scanner(System.in);
	}
	
	public void mainMenu() {
		boolean exitFlag = false;
		while (!exitFlag) {
			System.out.println("=====***** 학생 성적 관리 메뉴 *****=====");
			System.out.printf("1. 학생 정보 추가\n"
				+ "2. 전체 학생 목록 출력\n"
				+ "3. 특정 학생 검색\n"
				+ "4. 특정 학생 삭제\n"
				+ "5. 특정 학생 정보 수정\n"
				+ "6. 총점 내림차순 정렬 및 석차 부여\n"
				+ "9. 프로그램 종료\n");
			System.out.print("메뉴 번호 선택 : >>");
			int no = Integer.parseInt(scan.nextLine());
			switch (no) {
			case 1:
				System.out.println("****** 학생 정보 추가 ******");
				addStudent();
				break;
			case 2:
				System.out.println("****** 전체 학생 목록 출력 ******");
				printAll();
				break;
			case 3:
				System.out.println("****** 특정 학생 검색 ******");
				searchStudent();
				break;
			case 4:
				System.out.println("****** 특정 학생 삭제 ******");
				removeStudent();
				break;
			case 5:
				System.out.println("****** 특정 학생 정보 수정 ******");
				updateStudent();
				break;
			case 6:
				System.out.println("****** 총점 내림차순 정렬 및 석차 부여 ******");
				sortByTotalDesc();
				break;
			case 9:
				System.out.println("프로그램을 종료합니다.");
				exitFlag = true;
				if (scan != null) {
					scan.close();
				}
				break;
			default:
				System.out.printf("올바른 번호 선택 \n");
				break;
			}
		}
	}

	// 1. 학생 정보 추가
	private void addStudent() {
		System.out.printf("이름 : ");
		String name = scan.nextLine();
		System.out.printf("번호 : ");
		int id = Integer.parseInt(scan.nextLine());
		System.out.printf("국어 점수 : ");
		int kor = Integer.parseInt(scan.nextLine());
		System.out.printf("영어 점수 : ");
		int eng = Integer.parseInt(scan.nextLine());
		System.out.printf("수학 점수 : ");
		int math = Integer.parseInt(scan.nextLine());
		sc.addStudent(name, id, kor, eng, math);
		
	}

	// 2. 전체 학생 목록 출력
	private void printAll() {
		sc.printAll();
	}
	// 3. 특정 학생 검색
	private void searchStudent() {
		System.out.print("찾을 학생 이름 >>");
		String name = scan.nextLine();
		List<Student> findStudentList = sc.searchStudent(name);
		
		if(findStudentList == null) {
			System.out.println("잘못된 입력 / 이름 없음");
			return;
		}
		for (Student student : findStudentList) {
			System.out.println(student.toString());
		}
	}
	// 4. 특정 학생 삭제
	private void removeStudent() {
		System.out.print("삭제할 노래 제목 >>");
		String name = scan.nextLine();
		String returnMessage = sc.removeStudent(name);
		System.out.println(returnMessage);
		
	}
	// 5. 특정 학생 정보 수정
	private void updateStudent() {
		System.out.print("찾을 학생 이름 >>");
		String name = scan.nextLine();
		System.out.print("수정할 학생 이름 >>");
		String modifyName= scan.nextLine();
		String message = sc.updateStudent(name, modifyName);
		System.out.println(message);
	}
	// 6. 총점 내림차순 정렬 및 석차 부여
	private void sortByTotalDesc() {
		List<Student> ls = sc.sortByTotalDesc();
		for (Student student : ls) {
			System.out.println(student.toString());
		}
		
	}
}
