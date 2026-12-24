package Chap18.p38;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerSocketMain {

	public static void main(String[] args) throws IOException {
		ServerSocket serverSocket = null;
		Socket socket = null;
		System.out.printf("<<서버>>\n");
		try {
			// 1. 서버 소켓(전화기) 제작 : 서버가 허용한 포트 10000을 통해 클라이언트와 대화 가능
			serverSocket = new ServerSocket(10000);

			// 2. 클라이언트 전용 서버 소켓 생성
			// accept(): 대화 접속까지 무한 대기, 접속 요청 수락 시 소켓(전화기) 생성
			socket = serverSocket.accept();
			System.out.printf("클라이언트 연결 수락\n");
			System.out.printf("클라이언트 주소 : %s, 포트번호 : %d\n", socket.getInetAddress(), socket.getPort());

			// 3. 클라이언트 전용 서버 소켓의 송수화기 제작
			// 수화기(네트워크 속도 차이로 인해 버퍼링 설치)
			BufferedReader dis = new BufferedReader(new InputStreamReader(socket.getInputStream(), "UTF-8"));
			// 송화기(네트워크 속도 차이로 인해 버퍼링 설치),
			// new Scanner(System.in:키보드) -> new InputStreamReader(System.in,"UTF-8")
			PrintWriter dos = new PrintWriter(socket.getOutputStream(), true);
			BufferedReader keyboardIn = new BufferedReader(new InputStreamReader(System.in, "UTF-8"));

			// 4. 수신 스레드 지정(서버에서 받은 메세지를 화면에 출력)
			Thread receiver = new Thread(new Runnable() {
				@Override
				public void run() {
					try {
						String message = dis.readLine();
						while (message != null) {
							System.out.printf("\n[클라이언트 상대방] %s \n", message);
							if ("exit".equalsIgnoreCase(message.trim())) {
								System.out.printf("상대방이 대화를 종료했습니다.\n");
								break;
							}
							System.out.println("[나]");
							message = dis.readLine();
							
						}
					} catch (IOException e) {
						System.out.printf("클라이언트로부터 수신연결이 종료되었습니다 \n");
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
