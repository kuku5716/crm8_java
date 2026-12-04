package Chap05.p19;

public class TwoDimentionArray {

	public static void main(String[] args) {
		// 2차원 배열 int[][] 2행 3열 배열 선언
		int[][] intArray = new int[][] {{1,2,3},{4,5,6}};

		// intArray 주소값 출력
		System.out.printf("intArray 주소 %d \n", System.identityHashCode(intArray));
		System.out.printf("intArray[0] 주소 %d \n", System.identityHashCode(intArray[0]));
		System.out.printf("intArray[1] 주소 %d \n", System.identityHashCode(intArray[1]));

		// 0행 ~ 1단행
		for (int i = 0; i < 2; i++) {
			System.out.printf("%d행 \n",i);
			for (int j = 0; j < 3; j++) {
				System.out.printf("intArray[%d][%d] = %d \n",i, j,intArray[i][j]);
			}
		}
		System.out.printf("intArray[0] = %d \n",intArray[0]);
	}

}
