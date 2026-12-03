package Chap02.p17;

public class OverflowTest {

	public static void main(String[] args) {
		// 수의 범위에서 오버플로우 발생 시 계산방식
		// byte(1바이트: -128~127)
		int intData = 129;
		byte byteData = (byte)intData;
		System.out.printf("btye byteData = %d \n", byteData);
	}

}
