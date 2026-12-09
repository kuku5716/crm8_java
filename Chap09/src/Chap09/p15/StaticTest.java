package Chap09.p15;

public class StaticTest {

	public static void main(String[] args) {
		// Student 객체 3개
		Student student1 = new Student("강산",100,100,90);
		Student student2 = new Student("영희",90,90,90);
		Student student3 = new Student("철수",80,100,80);
		
		
		// 배열를 이용한 Student 관리
		Student[] studentArray = new Student[3];
		studentArray[0] = new Student("민수", 90, 90, 100);
		studentArray[1] = new Student("강수", 50, 60, 70);
		studentArray[2] = new Student("장수", 70, 90, 100);

		
		// 정적멤버변수에 공통인 학교이름 부여
		Student.schoolName = "자사고";
		
		// 3개 객체 출력
		System.out.printf("%s\n",student1);
		System.out.printf("%s\n",student2);
		System.out.printf("%s\n",student3);
		System.out.println();
		
		// for문을 이용한 Student 배열 출력 
		for (int i = 0; i < studentArray.length; i++) {
			System.out.printf("Student[%d] = %s \n", i, studentArray[i]);
		}
		
		// 현재 Student 객체 정적멤버변수를 이용해서 카운트체크해서 출력
		System.out.printf("Student 객체수 = %d \n",Student.studentObjectCount);
	}

}
