package Chap15.p24;

public class PriorityMain {

	public static void main(String[] args) {
		// 스레드 10개 생성 후 동시 실행 -> 누가 먼저 종료되는지 확인
		for (int i = 0; i < 10; i++) {
			MyThread myThread = new MyThread();
			myThread.setName("스레드"+i);
			if (i == 9) {
				myThread.setPriority(Thread.MAX_PRIORITY);
			}
			myThread.start();
		}

		System.out.println("The end = 메인스레드 종료");
	}

}
