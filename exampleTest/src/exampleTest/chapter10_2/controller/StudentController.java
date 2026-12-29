package exampleTest.chapter10_2.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import exampleTest.chapter10_2.model.Student;

public class StudentController {
	// 멤변
	private List<Student> ls;
	
	// 생성자
	public StudentController() {
		this.ls = new ArrayList<Student>();
	}
	// 멤함(겟터, 셋터)
	public List<Student> getLs() {
		return ls;
	}

	public void setLs(List<Student> ls) {
		this.ls = ls;
	}

	// 멤함(연산)
	// 1. 학생 정보 추가
	public String addStudent(String name, int id, int kor, int eng, int math) {
		Student student = new Student(name, id, kor, eng, math);
		// 중복체크
		boolean findFlag = ls.contains(student);
		if (findFlag == true) {
			return "중복된 학생정보 - " + student.toString();
		}
		
		boolean flag = ls.add(student);
		if (flag == false) {
			return "학생입력실패";
		}
		System.out.println("입력성공");
		return "학생입력성공";
	}
	// 2. 전체 학생 목록 출력
	public List<Student> printAll() {
		return ls;
	}
	// 3. 특정 학생 검색
	public Student searchStudent(String name, int id) {
		for (Student s : ls) {
			if (s.getName().equals(name) && s.getId() == id) {
				return s;
			}
		}
		return null;
	}
	// 4. 특정 학생 삭제
	public String removeStudent(String name) {
		if (name == null || name.length() == 0) {
			return new String ("삭제할 학생 이름 재입력");
		}
		for (Student student : ls) {
			if (student.getName().equals(name)) {
				ls.remove(student);
				return String.format("%s 학생 삭제 성공", student);
			}
		}
		return "삭제할 학생 이름이 없음";
	}
	// 5. 특정 학생 정보 수정
	public String updateStudent(String name, int id, int kor, int eng, int math) {
		Student s = new Student(name, id);
		int index = ls.indexOf(s);
		if (index == -1) {
			return "수정할 학생 정보 없음";
		}
		Student updateStu = ls.get(index);
		updateStu.setKor(kor);
		updateStu.setEng(eng);
		updateStu.setMath(math);
		updateStu.setTotal(kor + eng + math);
		updateStu.setAvg((double)updateStu.getTotal() / Student.SUBJECT_COUNT);
		
		return String.format("수정완료", updateStu);
	}
		
	// 6. 총점 내림차순 정렬 및 석차 부여
	public List<Student> sortByTotalDesc() {
		Collections.sort(ls, new Comparator<Student>() {
			// 음수, 0, 양수
			@Override
			
			public int compare(Student s1, Student s2) {
				int result = s2.getTotal() - s1.getTotal();
				if(result != 0) {
					return result;
				}
				
				return s2.getId()- s1.getId();
			}
		});
		int rankCount = 1;
		for (int i = 0; i < ls.size(); i++) {
			// 같은 총점일 때
			if (i > 0 && ls.get(i).getTotal() < ls.get(i-1).getTotal()) {
				rankCount = i + 1;
			}
			ls.get(i).setRank(rankCount);
		}
		
		
		return ls;
		
	}
	// 7. 직접입력
	public int userInputStudent(String name, int id, int kor, int eng, int math) {
		if (name == null || id == 0
				|| name.trim().length() == 0) {
			System.out.println("이름과 번호를 올바르게 입력");
			return 0;
		}
		Student student = new Student(name, id, kor, eng, math);
		for (Student student_ : ls) {
			if (student_.equals(student) == true) {
				System.out.println("이름과 번호가 중복된 데이터 존재");
				return -1;
			}
		}
		ls.add(student);
		System.out.println("입력성공");
		return 1;
	}
	
	// 8. 번호순 정렬
	public List<Student> sortstudent() {
		Collections.sort(ls);
		return ls;
	}
}
