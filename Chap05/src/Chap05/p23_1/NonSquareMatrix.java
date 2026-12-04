package Chap05.p23_1;

public class NonSquareMatrix {

	public static void main(String[] args) {
		int a[][] = new int[][] {{1,2},{3,4,5,6},{7,8,9}};
		for (int i = 0; i < a.length; i++) {
			System.out.printf("*** %d행 *** \n",i);
			for (int j = 0; j < a[i].length; j++) {
				System.out.printf("a[%d][%d] = %d \n",i,j,a[i][j]);
			}
		}

	}

}
