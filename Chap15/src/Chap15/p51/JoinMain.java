package Chap15.p51;

public class JoinMain {

	public static void main(String[] args) throws InterruptedException {
		// 2개 스레드 생성 후 실행
		MyThread1 myThread1 = new MyThread1();
		myThread1.setName("스레드1");
		MyThread2 myThread2 = new MyThread2(myThread1);
		myThread2.setName("스레드2");
		//일정 시간 동안 자신의 일을 실행
		myThread1.start();
		// myThread1이 작업하도록 3초동안 대기상태로 빠진 후 자신의 일 실행
		myThread2.start();
		// 메인 스레드를 0.01초동안 sleep 상태로 변경
		Thread.sleep(10);
		// 2개 스레드의 상태값 확인 후 출력
		System.out.printf("%s, %s \n", myThread1.getName(), myThread1.getState());
		System.out.printf("%s, %s \n", myThread2.getName(), myThread2.getState());
		// 메인 스레드가 myThread2 인터럽트 설정
		myThread2.interrupt();
		// 메인 스레드를 0.01초동안 sleep 상태로 변경
		Thread.sleep(10);
		// 2개 스레드의 상태값 확인 후 출력
		System.out.printf("%s, %s \n", myThread1.getName(), myThread1.getState());
		System.out.printf("%s, %s \n", myThread2.getName(), myThread2.getState());
		
	}
	

}
