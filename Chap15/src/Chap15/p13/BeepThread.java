package Chap15.p13;

import java.awt.Toolkit;

//1. Runnable 인터페이스 구현
public class BeepThread implements Runnable{
	//2. 오버라이딩 진행(main함수 == run함수)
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
		System.out.println("BeepThread 종료");
	}
	

}
