package Chap07.p26;

public class ThisTest {

	public static void main(String[] args) {
		// Student 객체를 만들어서 출력하는 기능 구현
		Student student = new Student();
		Student student2 = new Student("저길동", 2, 10);
		Student student3 = new Student("구길동", 3, 20,"자사고");
		Student student4 = new Student("마길동", 4, 21,"자사고",false);
		
		//출력
		System.out.println(student);
		System.out.println(student2);
		System.out.println(student3);
		System.out.println(student4);
	}

}
