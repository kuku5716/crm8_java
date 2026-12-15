package Chap15.p14;

import java.awt.Toolkit;

public class MultiThreadMain {

	public static void main(String[] args) throws InterruptedException {
		// 두가지 일을 진행
		// 1초 간격으로 숫자 0 ~ 4 출력
		// 1초 간격으로 비프음 소리 5번 출력

		// 스레드 객체 생성
		// 부 = 자
		Runnable run1 = new Runnable() {
			
			@Override
			public void run() {
				for (int i = 0; i < 5; i++) {
					Toolkit.getDefaultToolkit().beep();
					try {
						Thread.sleep(1000);
					} catch (InterruptedException e) {
						System.out.println("인터럽트예외처리");
					}
				}
			}
		};
		Runnable run2 = new Runnable() {
			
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
			}
		};
		
		//동시 실행
		//public Thread(Runnable task) {
		Thread myThread1 = new Thread(run1);
		Thread myThread2 = new Thread(run2);
		myThread1.start();
		myThread2.start();
		
		Thread mainThread = Thread.currentThread();
		mainThread.setName("메인스레드");
		System.out.printf("main getname() = %s \n", mainThread.getName());
		System.out.printf("실행중인 스레드 수 = %d \n", Thread.activeCount());

		System.out.println("The end!");
	}

}
