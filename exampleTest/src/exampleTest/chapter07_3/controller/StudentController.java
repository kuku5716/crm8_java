package exampleTest.chapter07_3.controller;

import java.util.ArrayList;
import java.util.List;
import exampleTest.chapter07_3.Student;

// view로부터 요청 접수 -> 데이터(모델)를 가져와서 연산 -> 뷰에 제공 
public class StudentController {
	// 인멤
	public static final int CUT_LINE = 60;
	private List<Student> ls;
	// 디생, 매생, 통합
	public StudentController() {
		this.ls = new ArrayList<Student>();
	}
	// 겟터, 셋터
	public List<Student> getLs() {
		return ls;
	}
	
	// 멤버 정보 로드
	public void studentLoad() {
		ls.clear();
		ls.add(new Student(1, "김길동", "자바", 100));
		ls.add(new Student(2, "박길동", "디비", 50));
		ls.add(new Student(3, "이길동", "화면", 85));
		ls.add(new Student(4, "정길동", "서버", 60));
		ls.add(new Student(5, "홍길동", "자바", 20));
		ls.add(new Student(6, "구길동", "자바", 20));
	}
	
	// 학생 성적 계산(총점, 평균)
	public double[] studentScorePrint() {
		double[] totalAvg = new double[2];
		double total = 0.0;
		for (Student s : ls) {
			total = total + s.getScore();
		}
		double average = total / ls.size();
		totalAvg[0] = total;
		totalAvg[1] = average;
		return totalAvg;
	}
	
	// 학생 합격 상태
	public String[] studentPassPrint() {
		String[] passArr = new String[ls.size()];
		for (int i = 0; i < ls.size(); i++) {
			Student s = ls.get(i);
			if (s.getScore() >= CUT_LINE) {
				passArr[i] = String.format("%s님은 합격",s.getName());
			} else {
				passArr[i] = String.format("%s님은 불합격",s.getName());
			}
		}
		return passArr;
	}
	
	// 학생 정보 검색
	public List<Student> studentFind(String name){
		List<Student> findStudent = new ArrayList<Student>();
		for (Student student : ls) {
			if (student.getName().equals(name)) {
				findStudent.add(student);
			} 
			
		}
		
		return findStudent;
	}
}
