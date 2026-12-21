package exampleTest.chapter05;

import java.util.HashSet;
import java.util.Set;

public class Exam07_4 {

	public static void main(String[] args) {
		Set<Integer> lottoSet = new HashSet<Integer>();
		
		while (true) {
			// 1. 랜덤 추출
			int number = (int)(Math.random()*(45-1+1)+1);
			// 2. Set에 데이터 추가(중복체크 불필요)
			lottoSet.add(number); 
			// 3. 등록된 사이즈가 6이면 추출 중지
			if (lottoSet.size() == 6) {
				break;
			}
		}
		// 4. 로또번호 출력
		for (Integer integer : lottoSet) {
			System.out.printf("%d ", integer);
		}
		// 5. 프로그램 종료
		
		System.out.println("\nThe end");
	}
}
