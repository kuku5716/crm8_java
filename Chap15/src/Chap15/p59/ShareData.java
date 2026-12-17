package Chap15.p59;

public class ShareData {
	private boolean isEmpty = true;
	private int data;
	public ShareData(int data) {
		this.data = data;
	}
	public synchronized void inputData(int data) throws InterruptedException {
		// 조건이 안 맞으면 대기상태
		if (!isEmpty) {
			// 상대 스레드가 나를 깨우지 않으면 무제한 대기
			wait();
		}
		this.data = data;
		this.isEmpty = false;
		// 다른 스레드가 wait() 상태를 깨운다
		notify();
		System.out.printf("입력데이터 : %d \n", data);
	}
	public synchronized void outputData() throws InterruptedException{
		if (isEmpty) {
			wait();
		}
		
		System.out.printf("출력데이터 : %d \n", data);
		this.data = 0;
		this.isEmpty = true;
		notify();
	}
}