package exampleTest.chapter10_2.view;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

import exampleTest.chapter10_2.controller.StudentController;
import exampleTest.chapter10_2.model.Student;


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
				+ "7. 사용자 직접 입력\n"
				+ "8. 번호순 정렬\n"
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
			case 7:
				System.out.println("****** 사용자 직접 입력******");
				userInputStudent();
				break;
			case 8:
				System.out.println("****** 번호순 정렬******");
				sortStudent();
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
		String name = randomName();
		int id = (int)(Math.random()*(100 - 1 + 1) + 1);
		int kor = (int)(Math.random()*(100 - 40 + 1) + 40);
		int eng = (int)(Math.random()*(100 - 40 + 1) + 40);
		int math = (int)(Math.random()*(100 - 40 + 1) + 40);
		String message = sc.addStudent(name, id, kor, eng, math);
		System.out.println(message);
	}
	// 랜덤 이름 생성
	public static String randomName() {
    List<String> firstName = Arrays.asList("김", "이", "박", "최", "정", "강", "조", "윤", "장", "임", "한", "오", "서", "신", "권", "황", "안",
        "송", "류", "전", "홍", "고", "문", "양", "손", "배", "조", "백", "허", "유", "남", "심", "노", "정", "하", "곽", "성", "차", "주",
        "우", "구", "신", "임", "나", "전", "민", "유", "진", "지", "엄", "채", "원", "천", "방", "공", "강", "현", "함", "변", "염", "양",
        "변", "여", "추", "노", "도", "소", "신", "석", "선", "설", "마", "길", "주", "연", "방", "위", "표", "명", "기", "반", "왕", "금",
        "옥", "육", "인", "맹", "제", "모", "장", "남", "탁", "국", "여", "진", "어", "은", "편", "구", "용");
    List<String> secondName = Arrays.asList("가", "강", "건", "경", "고", "관", "광", "구", "규", "근", "기", "길", "나", "남", "노", "누", "다",
        "단", "달", "담", "대", "덕", "도", "동", "두", "라", "래", "로", "루", "리", "마", "만", "명", "무", "문", "미", "민", "바", "박",
        "백", "범", "별", "병", "보", "빛", "사", "산", "상", "새", "서", "석", "선", "설", "섭", "성", "세", "소", "솔", "수", "숙", "순",
        "숭", "슬", "승", "시", "신", "아", "안", "애", "엄", "여", "연", "영", "예", "오", "옥", "완", "요", "용", "우", "원", "월", "위",
        "유", "윤", "율", "으", "은", "의", "이", "익", "인", "일", "잎", "자", "잔", "장", "재", "전", "정", "제", "조", "종", "주", "준",
        "중", "지", "진", "찬", "창", "채", "천", "철", "초", "춘", "충", "치", "탐", "태", "택", "판", "하", "한", "해", "혁", "현", "형",
        "혜", "호", "홍", "화", "환", "회", "효", "훈", "휘", "희", "운", "모", "배", "부", "림", "봉", "혼", "황", "량", "린", "을", "비",
        "솜", "공", "면", "탁", "온", "디", "항", "후", "려", "균", "묵", "송", "욱", "휴", "언", "령", "섬", "들", "견", "추", "걸", "삼",
        "열", "웅", "분", "변", "양", "출", "타", "흥", "겸", "곤", "번", "식", "란", "더", "손", "술", "훔", "반", "빈", "실", "직", "흠",
        "흔", "악", "람", "뜸", "권", "복", "심", "헌", "엽", "학", "개", "롱", "평", "늘", "늬", "랑", "얀", "향", "울", "련");
    Collections.shuffle(firstName);
    Collections.shuffle(secondName);
    return firstName.get(0) + secondName.get(0) + secondName.get(1);
	}
	// 2. 전체 학생 목록 출력
	private void printAll() {
		List<Student> ls = sc.printAll();
		for (Student student : ls) {
			System.out.println(student.toString());
		}
	}
	// 3. 특정 학생 검색
	private void searchStudent() {
		System.out.print("찾을 학생 이름 >>");
		String name = scan.nextLine();
		System.out.print("찾을 학생 번호 >>");
		int id = Integer.parseInt(scan.nextLine());
		Student student = sc.searchStudent(name, id);
		System.out.println(student);
	}
	// 4. 특정 학생 삭제
	private void removeStudent() {
		System.out.print("삭제할 학생 이름 >>");
		String name = scan.nextLine();
		String returnMessage = sc.removeStudent(name);
		System.out.println(returnMessage);
	}
	// 5. 특정 학생 정보 수정
	private void updateStudent() {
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
		String message = sc.updateStudent(name, id, kor, eng, math);
		System.out.println(message);
	}
	// 6. 총점 내림차순 정렬 및 석차 부여
	private void sortByTotalDesc() {
		List<Student> ls = sc.sortByTotalDesc();
		if (ls == null) {
			System.out.println("정렬할 객체가 없음");
		}
		for (Student student : ls) {
			System.out.println(student.toString());
		}
	}
	// 7. 직접입력
	private void userInputStudent() {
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
		sc.userInputStudent(name, id, kor, eng, math);
	}
	// 8. 이름순 정렬
		private void sortStudent() {
			sc.sortstudent();
		}
}
