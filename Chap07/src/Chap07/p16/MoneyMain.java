package Chap07.p16;

public class MoneyMain {

	public static void main(String[] args) {
		// 환산 정보 불러오기
		Money money = new Money(3000, 1313, 819.06, 1427.36, 196.95);
		double[] cur = new double[4];

		// money.setMoneyHave(3000); // 환산하려는 돈
		// money.setUsd(1313); // 현재 달러 환율
		// money.setJpy(819.06); // 현재 엔화 환율
		// money.setEur(1427.36); // 현재 유로화 환율
		// money.setCny(196.95); // 현재 위안화 환율

		money.currencyCal(cur);

		// 현재 환산하려는 돈 출력
		System.out.printf("환산하고자 하는 돈 : %.2f원 \n", money.moneyHave);

		// 원화를 각 통화로 환산 후 출력
		System.out.printf("달러 환산 : %.2f달러 \n", cur[0]);
		System.out.printf("엔 환산 : %.2f엔 \n", cur[1]);
		System.out.printf("위안 환산 : %.2f위안 \n", cur[2]);
		System.out.printf("유로 환산 : %.2f유로 \n", cur[3]);

		// 전체 정보 출력
		System.out.printf("%s \n", money.toString());
	}

}
