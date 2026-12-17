package exampleTest.chapter05;

import java.util.Random;

public class Exam06 {

	public static void main(String[] args) {
		
		Random random = new Random();
		
		int[] array = new int[10];
		int max = 0;
		int min = 0;
		
		for (int i = 0; i < array.length; i++) {
			array[i] = random.nextInt(10) + 1;
			if (max <= array[i]) {
				max = array[i];
			} 
			if(min >= array[i]) {
				min = array[i];
			} else if (min == 0) {
				min = array[0];
			}
			
			System.out.printf("%d ", array[i]);
		}
		System.out.println();
		System.out.printf("최대값 : %d \n", max);
		System.out.printf("최소값 : %d \n", min);
	}

}
