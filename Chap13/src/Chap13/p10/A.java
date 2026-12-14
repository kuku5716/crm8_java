package Chap13.p10;

public class A {
	//멤변(인멤,정멤,(인상수,정상수:명시적초기값)
	private int a = 3;
	
	//생성자(디생,매생,this통합,부모생성자책임), (static블럭)	
	//멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public void abc() {
		//지역변수
		int b = 5;
		
		//지역클래스 : 해당 멤버함수 안에서만 객체로 생성해서 사용
		//지역클래스에서 지역변수를 사용하면 해당 지역변수는 상수(final)가 됨
		class Local{
			//멤변, 생성자, 멤함수
			//지역클래스에서 지역변수를 사용하면 해당 지역변수를 지역클래스의 멤버변수로 복사
			void bcd() {
				System.out.printf("a = %d \n", a);
				System.out.printf("a = %d \n", b);
			}
		}
		//객체를 생성해서 지역클래스를 사용
		Local local = new Local();
		local.bcd();
	}
	
	//이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
}
