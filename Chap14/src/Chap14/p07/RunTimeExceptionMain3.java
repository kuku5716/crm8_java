package Chap14.p07;

import java.util.Arrays;

public class RunTimeExceptionMain3 {

	public static void main(String[] args) {
		// RunTimeException : 컴파일할 때는 나타나지 않음
		// 실행할 때 예외 발생
		int[] array = new int[] { 1, 2, 3 };

		try {
			for (int i = 0; i < array.length + 1; i++) {
				System.out.printf("array[%d] = %d \n", i, array[i]);
			}
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("배열 오류 발생");
			System.out.println(Arrays.toString(array));
		} catch (Exception e) {
			System.out.println("오류 발생");
		}

		System.out.println("The end!");

	}
}
