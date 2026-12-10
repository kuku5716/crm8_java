package Chap10.p28;

public class AnimalTest3 {

	public static void main(String[] args) {
		Object o1 = new Animal();
		Object o2 = new Dog();
		Object o3 = new Cat();
		Object o4 = new Bird();
		
		
		// Animal 객체를 만둘어서 m 멤버변수 출력
		Animal a = new Animal();
		a.staticPrint();

		// bird 객체를 만둘어서 m 멤버변수 출력
		Bird bird = new Bird();
		bird.staticPrint();
		
		// Animal a = new Bird() 부모참조변수 = 자식의 번지
		// 오버라이딩 시 a.cry() => 자식 cry 실행 
		// a.m  자식.m
		Animal a2 = new Bird();
		a2.staticPrint();
	}

}
