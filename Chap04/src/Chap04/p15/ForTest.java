package Chap04.p15;

public class ForTest {

	public static void main(String[] args) {
		// 반복문 99 ~ 0까지 99 96 93 ... 3 0
		for (int i = 99; i >= 0; i-=3) {
			System.out.printf("%-5d",i);
		}
	}

}
