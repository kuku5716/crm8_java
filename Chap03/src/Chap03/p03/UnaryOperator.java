package Chap03.p03;

public class UnaryOperator {
	
	public static void main(String[] args) {
		// 전치증감연산자 ++a, 후치증감연산자 b++ : 자신의 값 + 1 저장
		int num1 = 10;
		int data1 = ++num1;
		System.out.printf("num1 = %d, data1 = %d \n", num1, data1);
		
		int num2 = 10;
		int data2 = num2++;
		System.out.printf("num1 = %d, data2 = %d \n", num2, data2);
		
	}

}
