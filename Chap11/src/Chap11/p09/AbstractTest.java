package Chap11.p09;

public class AbstractTest {

	public static void main(String[] args) {
		//추상클래스는 본인 스스로 객체생성불가 -> 자식을 통해 객체생성가능
		
		// 다형성 구현
		Animal[] aArray = new Animal[] {new Bird(10), new Cat(20), new Dog(30)};
		
		for (int i = 0; i < aArray.length; i++) {
			aArray[i].cry();
			System.out.printf("aArray[%d].getNo() = %d \n", i, aArray[i].getNo());
			aArray[i].getNo();
		}
	}

}

