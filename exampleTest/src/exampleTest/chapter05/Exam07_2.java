package exampleTest.chapter05;


public class Exam07_2 {

	public static void main(String[] args) {
		// 1. 로또 배열 선언
		int[] lotto = new int[6];
		int number = 0;
		
		for (int i = 0; i < lotto.length; i++) {
			// 5. 무한반복문(중복되지 않는 숫자가 나올때까지 무한반복)
			while (true) {
				// 2. 랜덤값을 발생시켜 저장
				number = (int)(Math.random()*(45 - 1 + 1) + 1);
	
				// 3. 중복이 있는지 검사
				boolean findFlag = false;
				for (int j = 0; j < lotto.length; j++) {
					if (number == lotto[j]) {
						findFlag = true;
						System.out.println("중복발생");
						break;
					}
				}
				
				// 중복 발생 시 다시 랜덤값 추출
				if (findFlag == false) {
					break;
				}
			}
			
			// 해당 배열에 저장
			lotto[i] = number;
		}
		
		// 7. 로또번호 출력
		for (int i = 0; i < lotto.length; i++) {
			System.out.printf("%d ", lotto[i]);
		}
	}
}
