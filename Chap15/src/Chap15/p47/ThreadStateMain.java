package Chap15.p47;

public class ThreadStateMain {

	public static void main(String[] args) {
		// 1. 스레드 상태 점검 변수 선언
		// Enum : 상수값을 클래스화
		Thread.State state;

		// 2. 스레드 객체 생성
		Runnable run1 = new Runnable() {

			@Override
			public void run() {
				for (long i = 0; i < 1000_000_000_000L; i++) {

				}
			}
		};
		Thread thread = new Thread(run1);

		// 3. new 상태 출력
		state = thread.getState();
		System.out.println("현재 스레드 상태 : " + state);

		// 4. 스레드의 start() 상태 출력
		thread.start();
		state = thread.getState();
		System.out.println("현재 스레드 상태 : " + state);
		
		// 5. 스레드의 join() 상태
		try {
			thread.join();
			state = thread.getState();
			System.out.println("현재 스레드 상태 : " + state);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

}
