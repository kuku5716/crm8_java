package exampleTest.chapter10.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import exampleTest.chapter10.model.Student;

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
	public int addStudent(String name, int id, int kor, int eng, int math) {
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
	// 2. 전체 학생 목록 출력
	public void printAll() {
			List<Student> ls = getLs();
			for (Student student : ls) {
				System.out.println(student.toString());
			}
	}
	// 3. 특정 학생 검색
	public List<Student> searchStudent(String name) {
		if (name == null || name.length() == 0) {
			System.out.println("이름 잘못 입력");
			return null;
		}
		List<Student> findStudentList = new ArrayList<Student>();
		boolean findFlag = false;
		for (Student student : ls) {
			if(student.getName().equals(name)) {
				findStudentList.add(student);
				findFlag = true;
			}
		} 
		if (findFlag == false) {
			return null;
		}
		return findStudentList;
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
	public String updateStudent(String name, String modifyName) {
		if (name == null || name.length() == 0 || 
				modifyName == null || modifyName.length() == 0) {
		return new String ("찾을 학생 이름과 수정할 학생 이름 재입력");
	}
	
	for (Student student : ls) {
		if (student.getName().equals(name)) {
			student.setName(modifyName);
			return String.format("%s를 %s로 수정 완료", name, modifyName);
		}
	}
	return String.format("%s 학생 없음", name);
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
				
				return s2.getTotal()- s1.getTotal();
			}
		});
		return ls;
		
	}
}
