package Chap06.p06;

public class ScoreTest {

	public static void main(String[] args) {
		// 학생의 성적정보를 입력받고, 총점, 평군, 전체내용 출력
		// 홍길동, 8반, 10번, 남자, 100, 90
		Score score = new Score("홍길동", 8, 10, true, 100, 100, 90);

		// 2. 멤버변수에 값 등록
//		score.setName("홍길동");
//		score.setBan(8);
//		score.setNo(10);
//		score.setGender(true);
//		score.setKor(100);
//		score.setMath(100);
//		score.setSci(90);

		// 3. 총점 출력
		System.out.printf("총점 = %5d \n", score.total());

		// 4. 평균 출력
		System.out.printf("총점 = %5.2f \n", score.average());

		// 5. 전체내용 출력
		System.out.printf("%s \n", score.toString());
		System.out.printf("%s \n", score);
	}

}
