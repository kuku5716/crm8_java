package Chap05.p23;

public class NonSquareMatrix {

	public static void main(String[] args) {
		// 비정방행렬 : [0][2]/[1][3]
		int ia[][] = new int[][] { { 1, 2 }, { 3, 4, 5 } };
		for (int i = 0; i < ia.length; i++) {
			System.out.printf("*** %d행 *** \n", i);
			for (int j = 0; j < ia[i].length; j++) {
				System.out.printf("ia[%d][%d] = %d \n", i, j, ia[i][j]);
			}
		}

	}

}
