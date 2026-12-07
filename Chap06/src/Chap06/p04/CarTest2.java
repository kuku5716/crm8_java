package Chap06.p04;

public class CarTest2 {

	public static void main(String[] args) {
		// 절차지향 방식 자동차(컬러, 엔진종류, 운전자이름, 운전자 면허번호)(운전, 정지)
		// 자동차 변수
		String color = null;
		String type = null;
		String name = null;
		int no = 0;
		boolean obastacleFlag = true;

		//프로그램 시작
		//1. 자동차의 색과 엔진 종류 지정
		color = new String("하얀색");
		type = new String("디젤");
		
		//2. 운전자의 이름과 면허번호 지정
		name = new String("ABC");
		no = 12345679;
		
		//3. 운전자는 자동차를 운전함
		drive(color, type, name, no);
		
		//4. 장애물 감지
		if (obastacleFlag == true) {
			System.out.printf("장애물 존재 \n");
			stop(color, type, name, no);
		} else {
			System.out.printf("장애물 없음 \n");
			//4-1. 운전자는 자동차를 운전함
			drive(color, type, name, no);
		}
	}

	// 함수 선언식(운전 함수)
	public static void drive(String color, String type, String name, int no) {
		//만약 운전자 이름이 없다면 종료
		if (name == null || name.equals("") || !(no>=10000000 && no <=99999999)) {
			System.out.printf("사용자 이름 미등록");
			return;
		}
		// 모든 데이터가 잘 들어왔다면
	System.out.printf("%d 번호 면허보유 소지자인 %s님이 %s %s엔진을 운전 중\n",no, name, color, type);
	}
	// 함수 선언식(운전 함수)
	public static void stop(String color, String type, String name, int no) {
		//만약 운전자 이름이 없다면 종료
		if (name == null || name.equals("") || !(no>=10000000 && no <=99999999)) {
			System.out.printf("사용자 이름 미등록");
			return;
		}
		// 모든 데이터가 잘 들어왔다면
		System.out.printf("%d 번호 면허보유 소지자인 %s님이 %s %s엔진을 운전 중\n",no, name, color, type);
	}
}
