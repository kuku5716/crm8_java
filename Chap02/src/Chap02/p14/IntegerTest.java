package Chap02.p14;

public class IntegerTest {

	public static void main(String[] args) {
		// byte, short, int, long
		// byte : -128 ~ 127
		byte byteData = -128;
		System.out.printf("byteData = %d \n", byteData);
		
		//short : -32,768 ~ 32,767
		short shortData = 32767;
		System.out.printf("shortData = %d \n", shortData);
		
		//int : -2,147,483,648 ~ 2,147,483,647
		int intData = 2_147_483_647;
		System.out.printf("intData = %d \n", intData);
		
		//long : -9,223,372,036,854,775,808 ~ 9,223,372,036,854,775,807
		//long 데이터값 뒤에 L을 안 주면 정수 자료의 기본값인 int로 인지함
		long longData = 9_223_372_036_854_775_807L;
		System.out.printf("longData = %d \n", longData);
		
		// 실수형 변수에 정수값을 넣어도 문제가 발생하지 않음
		// 정수형 변수에 실수값을 넣을 때 문제가 발생
		// float 변수는 double 상수값을 못 받음
//		float floatData = 10.4f;
//		float floatData2 = 10;
		double doubleData = 10;
		System.out.printf("doubleData = %.15f \n", doubleData);

		
		long longData2 = (long)10.1234;
		System.out.printf("longData2 = %d \n", longData2);
		
	}

}
