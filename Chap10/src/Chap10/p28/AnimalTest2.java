package Chap10.p28;

public class AnimalTest2 {

	public static void main(String[] args) {
		// 동시 다형성 구현
		Animal[] aArray = new Animal[] {new Cat(10,20),new Dog(10,30),
				new Bird(10,40), new Animal(50)};
		for (int i = 0; i < aArray.length; i++) {
			aArray[i].cry();
			
		}
		

	}

}
