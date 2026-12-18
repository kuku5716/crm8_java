package Chap16.p28;

public class GenericInheritMain {

	public static void main(String[] args) {
		// 부모 클래스 선언 후 제네릭 멤버 함수 사용
		Parent parent = new Parent();
		parent.<Integer>print(new Integer(10));
		parent.print(20);
		
		// parent.<String>print(new String("abc"));
		// 자식클래스 선언 후 제네릭멤버함수 사용
		Child child = new Child();
		child.print(30);
	}

}
