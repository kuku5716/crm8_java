package Chap06.p05;

public class Car {
	//멤버변수
	String color;
	String type;
	String name;
	int no;
	boolean obstacleFlag;
	
	//멤버함수. getter, setter, 계산함수
	
	//멤버함수(운전)
	public void drive() {
		//만약 운전자 이름이 없다면 종료
		if (name == null || name.equals("") || !(no>=10000000 && no <=99999999)) {
			System.out.printf("사용자 이름 미등록");
			return;
		}
		// 모든 데이터가 잘 들어왔다면
	System.out.printf("%d 번호 면허보유 소지자인 %s님이 %s %s엔진을 운전 중\n",no, name, color, type);
	}
	//멤버함수(정지)
	public void stop() {
		//만약 운전자 이름이 없다면 종료
		if (name == null || name.equals("") || !(no>=10000000 && no <=99999999)) {
			System.out.printf("사용자 이름 미등록");
			return;
		}
		// 모든 데이터가 잘 들어왔다면
		System.out.printf("%d 번호 면허보유 소지자인 %s님이 %s %s엔진을 운전 중\n",no, name, color, type);
	}
	
	public Car() {}
	
	public Car(String color, String type, String name, int no, boolean obstacleFlag) {
		this.color = color;
		this.type = type;
		this.name = name;
		this.no = no;
		this.obstacleFlag = obstacleFlag;
	}
	
	//setter, getter 함수
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getNo() {
		return no;
	}
	public void setNo(int no) {
		this.no = no;
	}
	public boolean isObstacleFlag() {
		return obstacleFlag;
	}
	public void setObstacleFlag(boolean obstacleFlag) {
		this.obstacleFlag = obstacleFlag;
	}

}
