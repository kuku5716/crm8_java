package Chap15.p32;

public class SynchronizedMain {

	public static void main(String[] args) throws InterruptedException {
		// 1. 공유 객체 생성
		ShareData shareData = new ShareData();
		
		// 2. 두 개의 스레드 생성(1번방식)
		PlusThread pt1 = new PlusThread(shareData);
		pt1.setName("스레드1");
		PlusThread pt2 = new PlusThread(shareData);
		pt2.setName("스레드2");
		
		// 3. 첫번째 스레드를 실행
		pt1.start();
		// 4. 시간차 간격을 설정해서 문제를 발생시킨다
		Thread.sleep(1000);
		// 5. 두번째 스레드 실행
		pt2.start();
		
		System.out.println("메인스레드 종료");
	}

}
