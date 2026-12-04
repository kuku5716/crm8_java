package Chap05.p07;

public class IntegerArray {

	public static void main(String[] args) {
		// 정수형배열 객체타입 선언
		int[] intArray = new int[3];
		for(int i = 0; i < intArray.length; i++) {
			intArray[i] = i+3;
		}
				
		for(int i = 0; i < intArray.length; i++) {
		System.out.printf("int[%d] = %d \n", i, intArray[i]);
				}
	}

}
