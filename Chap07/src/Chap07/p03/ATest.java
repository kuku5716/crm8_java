package Chap07.p03;

public class ATest {

	public static void main(String[] args) {
		//1. A 객체 생성
		A a = new A(3,4);
		
		//2. 멤버변수 m = 3 저장, n = 4 저장
//		a.setM(3); -> 매개변수 있는 생성자를 통해 생략가능
//		a.setN(4);
		
		//3. 멤버변수 m, n 출력
		System.out.printf("a.m = %d \n", a.getM());
		System.out.printf("a.m = %d \n", a.getN());
		
		//4. 멤버함수 work1(), work2() 콜해서 사용
		a.work1();
//		a.work2(3);
	}

}
