package exampleTest.chapter05;

public class Exam02 {

	public static void main(String[] args) {
		int[] intArray = new int[10];
		for (int i = intArray.length - 1; i >= 0; i--) {
			intArray[i] = i + 1;
			System.out.printf("%d ", intArray[i]);
		}
		
		
	}

}
