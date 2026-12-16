package Chap15.p13;

import java.awt.Toolkit;

public class MultiThreadMain {

	public static void main(String[] args) throws InterruptedException {
		// 두가지 일을 진행
		// 1초 간격으로 숫자 0 ~ 4 출력
		// 1초 간격으로 비프음 소리 5번 출력

		// 스레드 객체 생성
		// 부 = 자
		//Runnable run1 = new BeepThread();
		//Runnable run2 = new SoundThread();
		// 자 = 자
		BeepThread run1 = new BeepThread();
		SoundThread run2 = new SoundThread();
		
		// 동시 실행
		Thread myThread1 = new Thread(run1);
		Thread myThread2 = new Thread(run2);

		// 데몬스레드 설정
		myThread1.setDaemon(true);
		myThread2.setDaemon(true);
		
		myThread1.start();
		myThread2.start();

		// 메인스레드 3초 멈춤
		Thread.sleep(3000);
		System.out.println("The end!");
	}

}
