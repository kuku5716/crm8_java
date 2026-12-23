package exampleTest.chapter07_2;

import java.util.HashSet;
import java.util.Set;

public class Run {
	//상수(커트라인 60점)
	public static final int CUT_LINE = 60;
	public static void main(String[] args) {
		Set<Student> set = new HashSet<Student>();
		set.add(new Student("김길동", "자바", 100));
		set.add(new Student("박길동", "디비", 50));
		set.add(new Student("이길동", "화면", 85));
		set.add(new Student("정길동", "서버", 60));
		set.add(new Student("홍길동", "자바", 20));
		
		for (Student student : set) {
			System.out.printf("%s \n", student);
		}
		
		System.out.println("==========학생 성적 출력==========");
		int sum = 0;
		for (Student student : set) {
			sum = sum + student.getScore();
		}
		System.out.printf("학생 점수 합계 : %d \n", sum);
		System.out.printf("학생 점수 평균 : %.1f \n", (double)sum / set.size());
		
		System.out.println("==========성적 결과 출력==========");
		for (Student student : set) {
		if (student.getScore() >= CUT_LINE) {
			System.out.printf("%s학생은 통과입니다. \n", student.getName());
		} else {
			System.out.printf("%s학생은 재시험 대상입니다. \n", student.getName());
		}
		}
	}
	
}
