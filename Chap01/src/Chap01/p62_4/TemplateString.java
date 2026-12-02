package Chap01.p62_4;

public class TemplateString {

	public static void main(String[] args) {
		// javascript =>	`나이 : ${age}`
		// java => 	 System.out.printf("나이 : %d",age)
		// 정수: %d , 실수: %f , 문자열: %s , 문자: %c
		int age = 26;
		System.out.printf("나이 : %d \n",age);
		
		String name = "이동준";
		System.out.printf("이름 : %s \n",name);
		
		double grade = 4.5;
		System.out.printf("학점 : %.1f \n",grade);
		
		//당신의 이름은 이동준이고, 나이는 26세이며, 학점은 4.5 입니다.
		System.out.printf("당신의 이름은 %s이고, 나이는 %d이며, 학점은 %.1f입니다. \n",name, age, grade);
		
		//정수값을 10진법(%d), 8진법(%o), 16진법(%x)
		System.out.printf("당신의 나이는 %d세이고 10진법으로는 26이다\n",age);
		System.out.printf("당신의 나이는 %o세이고 8진법으로는 26이다\n",age);
		System.out.printf("당신의 나이는 %x세이고 16진법으로는 26이다\n",age);
	}

}
