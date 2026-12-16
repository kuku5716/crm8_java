package Chap15.p50;

public class MyThread extends Thread{
	@Override
	public void run() {
		// 스레드 실행 도중 3초간 sleep 상태로 빠짐
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// 다른 스레드가 현재 스레드의 sleep(3초 대기중에)중 인터럽트를 발생시켜 해제시킴
			System.out.printf("3초간 sleep 중 인터럽트 발생으로 sleep 상태 해제 \n");
			for (long i = 0; i < 1_000_000_000_000_000_000L; i++) {
			}
		}
	}
}
