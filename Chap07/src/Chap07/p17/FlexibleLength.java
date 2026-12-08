package Chap07.p17;

public class FlexibleLength {

	public static void main(String[] args) {
		// 가변인자 : 함수명(1, 2, 3, 4, 5, 6) => 함수 매개변수(int a, int b, int c, int d, int e,
		// int f)
		// 가변인자 : 함수명(1, 2, 3, 4, 5, 6) => 함수 매개변수(int... array)
		// 가변인자 : 함수명(1, 2, 3, 4, 5, 6) => 함수 매개변수(int[] array) -> 오류가 생길수도 있음
		// 함수명(new int[]{1, 2, 3, 4, 5, 6}) => 함수 매개변수(int[] array)
		FlexibleLength.method(1, 2, 3, 4, 5, 6);
		FlexibleLength.method(new int[] {1, 2, 3, 4, 5, 6});
		int[] array1 = new int[] {11,12,13,14,15,16};
		FlexibleLength.method(array1);
		
		//FlexibleLength.method2(1,2,3,4,5,6); -> 오류
		FlexibleLength.method2(new int[] {1,2,3,4,5,6});
		int[] array2 = new int[] {11,12,13,14,15,16};
		//FlexibleLength.method(array2) -> 오류
		
		//문자열로 가변인수 처리
		FlexibleLength.method3("홍길동", "저길동", "마길동", "규길동");
	}

	public static void method(int... array1) {
		for (int i = 0; i < array1.length; i++) {
			System.out.printf("array1[%d]=%3d ", i, array1[i]);
		}
		System.out.println();
	}
	public static void method2(int[] array2) {
		for (int i = 0; i < array2.length; i++) {
			System.out.printf("array2[%d]=%3d ", i, array2[i]);
		}
		System.out.println();
	}
	public static void method3(String... array3) {
		for (int i = 0; i < array3.length; i++) {
			System.out.printf("array3[%d]=%10s ", i, array3[i]);
		}
		System.out.println();
	}

}
