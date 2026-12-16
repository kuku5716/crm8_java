package Chap15.p50;

public class ThreadSleepMain {

	public static void main(String[] args) throws InterruptedException {
		// 스레드 객체 생성
		MyThread thread = new MyThread();
		thread.setName("나의 스레드");
		// 스레드 실행
		thread.start();
		// 메인 스레드를 0.1초 동안 sleep 상태 설정
		Thread.sleep(100);
		System.out.printf("스레드이름 : %s, 스레드 상태 : %s \n", thread.getName(), thread.getState());
		// 메인 스레드에서 2.9초 남은 myThread의 TIME_WAITING에 인터럽트를 발생시킴
		thread.interrupt();
		Thread.sleep(100);
		System.out.printf("스레드이름 : %s, 스레드 상태 : %s \n", thread.getName(), thread.getState());
		
	}

}
