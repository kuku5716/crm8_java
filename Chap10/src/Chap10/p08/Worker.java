package Chap10.p08;

//부모가 Human
public class Worker extends Human {
	//멤버변수(인멤1개, 정멤) + 부모 인멤2개 => 3개
	int workerId;
	//생성자(오버로딩-this통합), 부모
	//자식은 반드시 부모생성자를 책임져야 함
	public Worker() {
		this(0, null, 0);
	}
	public Worker(int workerId, String name, int age) {
		super(name, age);
		this.workerId = workerId;
	}
	
	//멤버함수
	public int getWorkerId() {
		return workerId;
	}
	public void setWorkerId(int workerId) {
		this.workerId = workerId;
	}
	@Override
	public String toString() {
		String strData = String.format("name = %s, age = %d", this.getName(),this.getAge());
		return "Worker [workerId=" + workerId + ", " + strData + "]";
	}
	
}
