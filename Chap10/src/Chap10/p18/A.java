package Chap10.p18;

public class A extends Object{
	//멤변(인멤, 정멤)
	private int m;
	//생성자(디생, 매생, this통, 부모생성자책임)
	public A() {
		this(0);
	}
	public A(int m) {
		super();
		this.m = m;
	}
	
	//멤버함수(인스턴스 멤버함수, 정적 멤버함수, 오버로딩, 연산, 출력, getter, setter)
	public int getM() {
		return m;
	}
	public void setM(int m) {
		this.m = m;
	}
	public void abc() {
		System.out.println("A클래스에 있는 abc");
	}
	@Override
	public String toString() {
		return "A [m=" + m + "]";
	}
	
	
	
	
}
