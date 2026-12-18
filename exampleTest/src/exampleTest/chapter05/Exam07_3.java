package exampleTest.chapter05;

public class Exam07_3 {

	public static void main(String[] args) {

		int[] lotto = new int[6];
		for (int i = 0; i < lotto.length; i++) {
			lotto[i] = (int) (Math.random() * (45 - 1 + 1) + 1);
			for (int j = 0; j < i; j++) {
				if (lotto[i] == lotto[j]) {
				 System.out.printf("중복 발생으로 인한 로또 번호 재선택 \n");
					lotto[i] = (int) (Math.random() * (45 - 1 + 1) + 1);
					j = -1;
				}
			}
		}
		for (int i = 0; i < lotto.length; i++) {
			System.out.printf("%d ", lotto[i]);
		}
	}
}
