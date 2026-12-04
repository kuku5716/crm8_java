package Chap04.p22;

public class TimesTable {

	public static void main(String[] args) {
		// 구구단 작성
		for (int i = 1; i <10; i++) {
			System.out.printf("*** %d단 ***\n",i);
			for (int j = 1; j <10; j++) {
				System.out.printf("%d * %d = %d\n", i,j,i*j);
			}
		}
	}

}
