package Chap10.p08;

public class Human {
	//멤버변수(인멤, 정멤)
	private String name;
	private int age;
	//생성자(오버로딩-this통합)
	public Human() {
		this(null, 0);
	}
	public Human(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}
	
	//멤버함수(인멤함, 정멤함 : getter, setter, calculate, print)
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
	public void eat() {
		System.out.printf("%s 사람이 먹습니다.\n",name);
	}
	
	public void sleep() {
		System.out.printf("%s 사람이 잡니다.\n",name);
	}
	
	@Override
	public String toString() {
		return "Human [name=" + name + ", age=" + age + "]";
	}
	
	

	
}
