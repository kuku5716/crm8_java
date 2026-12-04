package Chap05.p10;

public class IntegerArray {

	public static void main(String[] args) {
		// 정수형배열 객체타입 선언. 선언 시 초기값 입력
		// new int[] 생략 가능
		// int[] intArray = {10, 20, 30};
		int[] intArray = null;
		intArray = new int[] {10, 20, 30};
		
		// 정수형배열 출력
		for(int i = 0; i < intArray.length; i++) {
			System.out.printf("int[%d] = %d \n", i, intArray[i]);
		}		
	}

}
