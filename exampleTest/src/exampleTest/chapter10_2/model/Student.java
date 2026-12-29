package exampleTest.chapter10_2.model;

import java.util.Objects;

public class Student implements Comparable<Student>{
	public static final int SUBJECT_COUNT = 3;
	private String name;
	private int id;
	private int kor;
	private int eng;
	private int math;
	
	private int total;
	private double avg;
	private int rank = 1;
	//디생
	public Student() {
		this(null,0,0,0,0);
	}
	
	public Student(String name, int id) {
		this(name, id, 0, 0, 0);
	}
	
	//매생
	public Student(String name, int id, int kor, int eng, int math) {
		super();
		this.name = name;
		this.id = id;
		this.kor = kor;
		this.eng = eng;
		this.math = math;
		this.total = kor + eng + math;
		this.avg = (double) this.total / SUBJECT_COUNT;
	}
	// 멤함 게터/셋터
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getKor() {
		return kor;
	}

	public void setKor(int kor) {
		this.kor = kor;
	}

	public int getEng() {
		return eng;
	}

	public void setEng(int eng) {
		this.eng = eng;
	}

	public int getMath() {
		return math;
	}

	public void setMath(int math) {
		this.math = math;
	}
	public void setTotal(int total) {
		this.total = total;
	}
	public void setAvg(double avg) {
		this.avg = avg;
	}
	
	public int getTotal() {
		total = getKor() + getEng() + getMath();
		return total;
	}
	public double getAvg() {
		avg = Math.round((double)(getTotal()) / 3 * 100) / 100.0;
		return avg;
	}
	
	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}
	
	
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
	
	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Student)) {
			return false;
		}
		Student s = (Student) obj;
		return this.id == s.id;
	}

	@Override
	public String toString() {
		return name + "(" + id + "번)-국어:" + kor + " 영어:" + eng + " 수학:" + math + " | 총점:" + total +
				" 평균: " + getAvg() + " 석차: " + rank;
	}

	@Override
	public int compareTo(Student s) {
		return this.id - s.id;
	}
	
	
	
}
