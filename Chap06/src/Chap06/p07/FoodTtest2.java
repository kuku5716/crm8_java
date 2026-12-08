package Chap06.p07;

public class FoodTtest2 {

	public static void main(String[] args) {
		// 음식 정보 불러오기
		// 소고기, 동물성, 단백질 20.2, 탄수화물 0, 지방 14, 육류
		Food food = new Food("소고기","동물성",20.2,0,14,true);

		// 멤버변수 값 등록
//		food.setFoodname("소고기");
//		food.setFoodtype("동물성");
//		food.setPro(20.2);
//		food.setCar(0);
//		food.setFat(14);
//		food.setIsmeat(true);

		// 칼로리 계산값 출력
		System.out.printf("칼로리 : %5.2fkcal \n", food.kcal());

		// 건강에 좋은 음식인지
		System.out.printf("%s \n", food.healthy());

		// 전체 내용 출력
		System.out.printf("음식이름/음식종류/단백질/탄수화물/지방/육류여부/칼로리/단백질 비율\n");
		System.out.printf("%s \n", food.toString());
	}

}
