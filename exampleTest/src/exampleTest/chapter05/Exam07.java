package exampleTest.chapter05;

import java.util.Random;

public class Exam07 {

	public static void main(String[] args) {
		Random random = new Random();

		int[] rotto = new int[6];
		for (int i = 0; i < rotto.length; i++) {
			rotto[i] = random.nextInt(45) + 1;
			for (int a = 0; a < i; a++) {
				if (rotto[i] == rotto[a]) {
					rotto[i] = random.nextInt(45) + 1;
					a = -1;
				}
			}
			System.out.printf("%d ", rotto[i]);
		}
	}
}
