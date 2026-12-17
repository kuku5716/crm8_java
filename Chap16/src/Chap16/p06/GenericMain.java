package Chap16.p06;

public class GenericMain {

	public static void main(String[] args) {
		Apple apple = new Apple();
		Pencil pencil = new Pencil();
		
		//Goods에 Apple, Pencil 등록
		Goods<Apple> goods = new Goods<Apple>(apple);
		goods.setT(apple);
		Apple apple3 = goods.getT();
		
		Goods<Pencil> goods3 = new Goods<Pencil> (pencil);
		goods3.setT(pencil);
		Pencil pencil3 = goods3.getT();
		
		// 모든 클래스를 만들지 않고, Object 멤버변수로 하게 되면, 1개만 생성하면 됨
		// 문제점 : 다운캐스팅, 해당 클래스가 아니면 ClassCastException 발생
		// Object 대신에 generic 사용 시 다운캐스팅과 ClassCastException 발생하지 않음
		
		Goods<String> goods4 = new Goods<String>("a");
		goods4.setT(new String("b"));
		String str = goods4.getT();
		System.out.println(str);
	}

}
