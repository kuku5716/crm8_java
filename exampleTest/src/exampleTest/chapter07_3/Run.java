package exampleTest.chapter07_3;

import exampleTest.chapter07_3.view.StudentView;

public class Run {
	//상수(커트라인 60점)
	public static final int CUT_LINE;
	static {
	CUT_LINE = 60;
	}
	public static void main(String[] args) {
		// 화면 객체 생성 실행
		StudentView sv = new StudentView();
		sv.studentMenu();
		System.out.println("프로그램이 종료되었습니다.");
		
	}
	
}
