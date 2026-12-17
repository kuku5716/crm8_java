package Chap16.p06;

public class Goods<T> {
	// 멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	private T t;
	// 생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public Goods(T t) {
		super();
		this.t = t;
	}
	// 멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public T getT() {
		return this.t;
	}
	public void setT(T t) {
		this.t = t;
	}
}
