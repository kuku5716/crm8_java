package Chap10.p18;

public class B extends A {
	//멤변(인멤, 정멤)
	private int n;
	//생성자(디생, 매생, this통, 부모생성자책임)
	public B() {
		this(0,0);
	}
	public B(int n, int m) {
		super(m);
		this.n = n;
	}
	
	//멤버함수(인스턴스 멤버함수, 정적 멤버함수, 오버로딩, 연산, 출력, getter, setter)
	public int getN() {
		return n;
	}
	public void setN(int n) {
		this.n = n;
	}
	public void bcd() {
		System.out.println("B클래스에 있는 bcd");
	}
	@Override
	public String toString() {
		String strData = String.format("m = %d", this.getM());
		return "B [n=" + n + ", " + strData + "]";
	}
	
}
