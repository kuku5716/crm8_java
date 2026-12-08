package Chap06.p07;

public class FoodTtest3 {

	public static void main(String[] args) {
		// 음식 정보 불러오기
		// 라면, 가공식품, 단백질 12, 탄수화물 77, 지방 16, 육류아님
		Food food = new Food("라면","가공식품",12.0,77.0,16.0,false);

		// 멤버변수 값 등록
//		food.setFoodname("라면");
//		food.setFoodtype("가공식품");
//		food.setPro(12.0);
//		food.setCar(77);
//		food.setFat(16.0);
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
