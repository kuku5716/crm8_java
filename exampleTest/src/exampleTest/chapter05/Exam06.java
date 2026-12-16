package exampleTest.chapter05;

import java.util.Random;

public class Exam06 {

	public static void main(String[] args) {
		
		Random random = new Random();
		
		int[] array = new int[10];
		
		for (int i = 0; i < array.length; i++) {
			array[i] = random.nextInt(10) + 1;
			System.out.printf("%d ", array[i]);
		}
	}

}
