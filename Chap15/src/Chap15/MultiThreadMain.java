package Chap15;

import java.awt.Toolkit;

public class MultiThreadMain {

	public static void main(String[] args) throws InterruptedException {
		// 두가지 일을 진행
		//1초 간격으로 숫자 0 ~ 4 출력
		//1초 간격으로 비프음 소리 5번 출력
		
		//스레드 객체 생성
		BeepThread bt = new BeepThread();
		SoundThread st = new SoundThread();
		
		bt.start();
		st.start();
		
		System.out.println("The end!");
	}

}
