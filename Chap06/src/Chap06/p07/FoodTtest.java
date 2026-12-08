package Chap06.p07;

public class FoodTtest {

	public static void main(String[] args) {
		// 음식 정보 불러오기
		// 계란, 동물성, 단백질 6.3, 탄수화물 0.6, 지방 5.0, 육류아님
		Food food = new Food("계란", "축산물", 6.3, 0.6, 5.0, false);

		// 멤버변수 값 등록
//		food.setFoodname("계란");
//		food.setFoodtype("축산물");
//		food.setPro(6.3);
//		food.setCar(0.6);
//		food.setFat(5.0);
//		food.setIsmeat(false);

		// 칼로리 계산값 출력
		System.out.printf("칼로리 : %5.2fkcal \n", food.kcal());

		// 건강에 좋은 음식인지
		System.out.printf("%s \n", food.healthy());

		// 전체 내용 출력
		System.out.printf("음식이름/음식종류/단백질/탄수화물/지방/육류여부/칼로리/단백질 비율\n");
		System.out.printf("%s \n", food.toString());
	}

}
