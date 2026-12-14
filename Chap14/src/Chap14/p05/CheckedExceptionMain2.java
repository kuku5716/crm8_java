package Chap14.p05;

public class CheckedExceptionMain2 {

	public static void main(String[] args) {
		//ClassNotFoundException : 해당 클래스를 못 찾으면 예외 발생
		try {
			Class classObj = Class.forName("java.lang.ABC");
		} catch (ClassNotFoundException e) {
//			System.out.println("해당되는 클래스가 존재하지 않습니다.");
			System.out.println("처리 완료,");
		}
		
		System.out.println("The end!");
	}

}
