package Chap13.p08;

import Chap13.p08.A.StaticInnerA;

public class InnerMain {

	public static void main(String[] args) {
		// 인멤 이너클래스의 객체 생성 방법
		// 아우터클래스 a = new 아우터클래스();
		// 아우터클래스.이너클래스 a = new 아우터클래스.이너클래스()

		// 정적멤버클래스로 객체 생성 방법
		// 아우터클래스, 이너클래스 a = new 아우터클래스, 이너클래스()
		A.StaticInnerA sia = new A.StaticInnerA();
		sia.bcd();
		
		System.out.printf("StaticInnerA.ssia = %d \n", StaticInnerA.ssia);
	}

}
