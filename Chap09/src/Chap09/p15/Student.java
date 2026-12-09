package Chap09.p15;

public class Student {
	//멤버변수(인변, 정변) private
	//인스 멤변
	private String studentName;
	private int kor;
	private int eng;
	private int math;
	
	//정적멤버변수 count 추가
	static String schoolName;
	static int studentObjectCount;
	
	//생성자	
	public Student() {
		this("", 0, 0, 0);
	}
	
	public Student(String studentName, int kor, int eng, int math) {
		super();
		Student.studentObjectCount++;
		this.studentName = studentName;
		this.kor = kor;
		this.eng = eng;
		this.math = math;
	}

	//getter, setter, calculate, print
	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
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

	public static String getSchoolName() {
		return schoolName;
	}

	public static void setSchoolName(String schoolName) {
		Student.schoolName = schoolName;
	}

	public static int getStudentObjectCount() {
		return studentObjectCount;
	}

	public static void setStudentObjectCount(int studentObjectCount) {
		Student.studentObjectCount = studentObjectCount;
	}
	
	public int calculate() {
		return kor + eng + math;
	}

	@Override
	public String toString() {
		String strData = String.format("calculate = %d, 학교명= %s",calculate(),Student.schoolName);
		return "Student [studentName=" + studentName + ", kor=" + kor + ", eng=" + eng + ", math=" + math + ", " + strData + "]";
	}
	
	
	
}
