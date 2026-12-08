package Chap07.p16;

public class Money {
	// 멤버변수
	double moneyHave;
	double usd; // 미국 달러
	double jpy; // 일본 엔화
	double eur; // 유로
	double cny; // 중국 위안

	// 디폴트 생성자
	public Money() {
		System.out.println("디폴트 생성자");
	}

	// 매개변수 있는 생성자
	public Money(double moneyHave, double usd, double jpy, double eur, double cny) {
//		super();
//		System.out.println("매개변수 생성자");
		this.moneyHave = moneyHave;
		this.usd = usd;
		this.jpy = jpy;
		this.eur = eur;
		this.cny = cny;
	}

//	public double getMoneyHave() {
//		return moneyHave;
//	}
//	public void setMoneyHave(double moneyHave) {
//		this.moneyHave = moneyHave;
//	}
//	public double getUsd() {
//		return usd;
//	}
//	public void setUsd(double usd) {
//		this.usd = usd;
//	}
//	public double getJpy() {
//		return jpy;
//	}
//	public void setJpy(double jpy) {
//		this.jpy = jpy;
//	}
//	public double getEur() {
//		return eur;
//	}
//	public void setEur(double eur) {
//		this.eur = eur;
//	}
//	public double getCny() {
//		return cny;
//	}
//	public void setCny(double cny) {
//		this.cny = cny;
//	}

	// 환율계산
	public void currencyCal(double[] cur) {
		cur[0] = moneyHave / usd;
		cur[1] = moneyHave / jpy * 100;
		cur[2] = moneyHave / cny;
		cur[3] = moneyHave / eur;

	}

	// 전체 정보 출력
	public String toString() {

		double[] cur = new double[4];
		currencyCal(cur);
		String strData = "";
		for (int i = 0; i < cur.length; i++) {
			strData += String.format("%10.2f", cur[i]);
		}

		return "[" + moneyHave + "원, " + usd + "달러, " + jpy + "엔, " + eur + "유로, " + cny + "위안" + ", " + strData + "]";
	}
}
