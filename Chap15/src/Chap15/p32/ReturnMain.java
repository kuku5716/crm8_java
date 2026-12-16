package Chap15.p32;

public class ReturnMain {

	public static void main(String[] args) {
		// return이란
		// 1. 함수를 시작하고 돌아가서 끝. return값(돌려주는 값, 9가지 + void)
		// 2. 함수 안에서만 사용
		// 3. 함수 실행 시 누군가가 그 함수를 불러줘야 함
		// 4. main()은 jvm이 부름
		System.out.println(1);
		System.out.println(2);
		sum(10);
//		System.out.printf("sumValue = %d \n", sum(10));
	}
	public static void sum(int num) {
		int sumValue = 0;
		for (int i = 0; i < num; i++) {
			if (i == 5) {
				return;
			}
			sumValue = sumValue + i;
		}
	}
}
