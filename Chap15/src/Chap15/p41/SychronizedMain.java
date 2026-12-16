package Chap15.p41;

public class SychronizedMain {

	public static void main(String[] args) {
		// 1. 공유데이터객체 생성
		ShareData shareData = new ShareData();
		
		// 2. 공유데이터를 활용하는 스레드 3개 생성
		Runnable run1 = new Runnable() {
			@Override
			public void run() {
				shareData.abc();
			}
		};
		Runnable run2 = new Runnable() {
			@Override
			public void run() {
				shareData.bcd();
			}
		};
		Runnable run3 = new Runnable() {
			@Override
			public void run() {
				shareData.cde();
			}
		};
		// 3. 스레드 시작
		Thread th1 = new Thread(run1);
		Thread th2 = new Thread(run2);
		Thread th3 = new Thread(run3);
		
		th1.start();
		th2.start();
		th3.start();
	}

}
