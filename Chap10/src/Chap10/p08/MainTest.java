package Chap10.p08;

public class MainTest {

	public static void main(String[] args) {
		// Human 객체 생성 후 출력
		Human human = new Human("홍길동", 40);
		human.setName("저길동");
		human.setAge(50);
		human.eat();
		human.sleep();
		
		System.out.printf("%s", human);
		System.out.println();
		
		// Student 객체 생성
		Student student = new Student(10,"김민수",30);
		System.out.printf("%s", student);
		System.out.println();
		student.setStudentId(20);
		student.setName("수길동");
		student.setAge(40);
		student.eat();
		student.sleep();
		
		// Worker 객체 생성
		Worker worker = new Worker(10,"오길동",50);
		System.out.printf("%s", worker);
		System.out.println();
		worker.setWorkerId(100);
		worker.setName("워커");
		worker.setAge(30);
		worker.eat();
		worker.sleep();
		
	}

}
