package Chap06.p07;

public class Food {
	// 멤버변수(음식 이름, 음식 종류, 단백질, 탄수화물, 지방, 육류여부)
	String foodname;
	String foodtype;
	double pro; //단백질
	double car; //탄수화물
	double fat; //지방
	boolean ismeat; //육류여부
	
	public Food() {
//		System.out.println("디폴트생성자");
	}
	
	public Food(String foodname, String foodtype, double pro, double car, double fat, boolean ismeat) {
		this.foodname = foodname;
		this.foodtype = foodtype;
		this.pro = pro;
		this.car = car;
		this.fat = fat;
		this.ismeat = ismeat;
	}

	// 멤버함수 getter, setter
//	public String getFoodname() {
//		return foodname;
//	}
//
//	public void setFoodname(String foodname) {
//		this.foodname = foodname;
//	}
//
//	public String getFoodtype() {
//		return foodtype;
//	}
//
//	public void setFoodtype(String foodtype) {
//		this.foodtype = foodtype;
//	}
//
//	public double getPro() {
//		return pro;
//	}
//
//	public void setPro(double pro) {
//		this.pro = pro;
//	}
//
//	public double getCar() {
//		return car;
//	}
//
//	public void setCar(double car) {
//		this.car = car;
//	}
//
//	public double getFat() {
//		return fat;
//	}
//
//	public void setFat(double fat) {
//		this.fat = fat;
//	}
//
//	public boolean isIsmeat() {
//		return ismeat;
//	}
//
//	public void setIsmeat(boolean ismeat) {
//		this.ismeat = ismeat;
//	}

	// 칼로리 계산 함수(탄수화물 * 4 + 단백질 * 4 + 지방 * 9)
	public double kcal() {
		return car * 4 + pro * 4 + fat * 9;
	}

	// 단백질 함량 비율 함수(단백질 / 탄단지)
	public double prorate() {
		return Math.round((pro / (car + pro + fat)) * 100) / 100.0;
	}

	// 건강에 좋은 식단인지 판별(육류인지 아닌지, 단백질함량이 50% 이상인지)
	public String healthy() {
		if (ismeat == true && prorate() >= 0.5) {
			return "좋은 육류식단";
		} else if (ismeat == false && prorate() >= 0.5) {
			return "좋은 식단";
		} else {
			return "일반 식단";
		}
	}

	// 전체 출력
	@Override
	public String toString() {
		return "[" + foodname + ", " + foodtype + ", " + pro + "g, " + car + "g, " + fat + "g, " + ismeat + ", " + kcal()
		    + "kcal, " + prorate() + "]";
	}

}
