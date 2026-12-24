package Chap18.p37;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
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
			DataInputStream dis = new DataInputStream(new BufferedInputStream(socket.getInputStream()));
			// 송화기(네트워크 속도 차이로 인해 버퍼링 설치)
			DataOutputStream dos = new DataOutputStream(new BufferedOutputStream(socket.getOutputStream()));
			
			// 4. 대화를 나누는 프로토콜
			// 수신자 수신
			// readUTF() : 읽을 때까지 무한 대기
			String message = dis.readUTF();
			System.out.printf("클라이언트 메세지 : %s", message);
			// 수신자 송신
			// 송신할 때 1024바이트가 모여서 한번에 전송
			dos.writeUTF("어서오세요~~~!");
			dos.flush(); // 1024바이트가 모이기 전에 바로 전송

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (serverSocket != null) {
				serverSocket.close();
			}
			if (socket != null) {
				socket.close();
			}
		}

	}

}
