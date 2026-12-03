package Chap02.p19;

public class DataOperator {

	public static void main(String[] args) {
		// int = byte + byte (-128 ~ 127)
		byte byteData1 = 10;
		byte byteData2 = 20;
		//byte byteSum = byteData1 + byteData2; //두 값의 합이 int가 되므로 오류발생
		int intSum = byteData1 + byteData2; 
		System.out.printf("%d = %d + %d \n", intSum, byteData1, byteData2);
		
		// int = short + short (-32,768 ~ 32,768)
		short shortData1 = 10;
		short shortData2 = 20;
		int intSum2 = shortData1 + shortData2;
		System.out.printf("%d = %d + %d \n", intSum2, shortData1, shortData2);
		
		// 자바 int => 10 / 3 = 3
		// 자바스크립트 int => 10 / 3 = 3.33333
		float floatData1 = 10 / 3;
		System.out.printf("%f = %d / %d \n", floatData1, 10, 3);
		float floatData2 = 10 / 3.0f;
		System.out.printf("%f = %d / %d \n", floatData2, 10, 3);
		
		
	}

}
