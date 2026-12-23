package exampleTest.chapter07_3;

import java.util.Objects;

public class Student implements Comparable<Student> {
	private int no;
	private String name;
	private String subject;
	private int score;
	
	public Student() {
		// TODO Auto-generated constructor stub
	}

	public Student(int no, String name, String subject, int score) {
		super();
		this.no = no;
		this.name = name;
		this.subject = subject;
		this.score = score;
	}

	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	@Override
	public String toString() {
		return String.format("번호 : %d / 이름 : %s / 과목 : %s / 점수 : %d \n", no, name, subject, score);
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(no);
	}
	
	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Student)) {
			return false;
		}
		Student student = (Student) obj;
		return this.no == student.no ;
		
	}

	@Override
	public int compareTo(Student s) {
		return this.no - s.no;
	}
	
	public String inform() {
		return this.toString();
	}
}
