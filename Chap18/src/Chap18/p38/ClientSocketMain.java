package Chap18.p38;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientSocketMain {

	public static void main(String[] args) throws IOException {
		Socket socket = null;
		// 1. 클라이언트 소켓(전화기) 제작
		
		System.out.printf("<<클라이언트>>\n");
		try {
			socket = new Socket("192.168.0.97",10000);
			System.out.printf("상대방 서버와 접속 성공\n");
			System.out.printf("서버 주소 : %s, 포트번호 : %d \n", socket.getInetAddress(), socket.getPort());
			
			// 2. 송수화기 제작
			// 수화기(네트워크 속도 차이로 인해 버퍼링 설치)
			BufferedReader dis = new BufferedReader(new InputStreamReader(socket.getInputStream(),"UTF-8"));
			// 송화기(네트워크 속도 차이로 인해 버퍼링 설치), 
			// new Scanner(System.in:키보드) -> new InputStreamReader(System.in,"UTF-8") 
			PrintWriter dos = new PrintWriter(socket.getOutputStream(), true);
			BufferedReader keyboardIn = new BufferedReader(new InputStreamReader(System.in,"UTF-8"));
			
			// 3. 수신 스레드 지정(서버에서 받은 메세지를 화면에 출력)
			Thread receiver = new Thread(new Runnable() {
				@Override
				public void run() {
					try {
						String message = dis.readLine();
					while (message != null) {
						System.out.printf("\n[서버 상대방] %s\n", message);
						if ("exit".equalsIgnoreCase(message.trim())) {
							System.out.printf("상대방이 대화를 종료했습니다.\n");
							break;
						}
						System.out.println("[나]");
						message = dis.readLine();
					}
				} catch (IOException e) {
					System.out.printf("서버로부터 수신연결이 종료되었습니다 \n");
				}
				}
			});
			// 데몬 스레드
			receiver.setDaemon(true);
			receiver.start();
			
			// 4. 송신 스레드 지정(클라이언트가 화면에서 입력, 한글을 서버로 전송)
			// 사용자가 키보드 입력 후 엔터를 누를 때까지 대기하다가 입력 후 엔터를 누르면 상대에게 전송
			// 사용자가 exit를 입력하면 무한루프를 종료
			System.out.println("[나]");
			String sendMessage = keyboardIn.readLine();
			while (sendMessage != null) {
				dos.printf("%s\n", sendMessage);
				if ("exit".equalsIgnoreCase(sendMessage)) {
					System.out.printf("대화 종료\n");
					break;
				}
				System.out.println("[나]");
				sendMessage = keyboardIn.readLine();
			} 
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (socket != null) {
				socket.close();
			}
		}

		System.out.println("프로그램 종료");
	}

}
