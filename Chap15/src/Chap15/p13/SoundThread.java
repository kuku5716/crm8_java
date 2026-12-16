package Chap15.p13;


//1. Thread 상속
public class SoundThread implements Runnable {

	// 2. 오버라이딩 진행(main함수 == run함수)
	@Override
	public void run() {
		for (int i = 0; i < 5; i++) {
			System.out.printf("땡 \n");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				System.out.println("인터럽트예외처리");
			}
		}
		System.out.println("SoundThread 종료");
	}
}
