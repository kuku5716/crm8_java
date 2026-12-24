package Chap18.p37;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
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
			DataInputStream dis = new DataInputStream(new BufferedInputStream(socket.getInputStream()));
			// 송화기(네트워크 속도 차이로 인해 버퍼링 설치)
			DataOutputStream dos = new DataOutputStream(new BufferedOutputStream(socket.getOutputStream()));
			
			// 3. 대화를 나누는 프로토콜
			// 송신할 때 1024바이트가 모여서 한번에 전송
			dos.writeUTF("안녕하세요! 반갑습니다!");
			dos.flush(); // 1024바이트가 모이기 전에 바로 전송
			// 4. 송신자 수신 
			// readUTF() : 읽을 때까지 무한 대기
			String message = dis.readUTF();
			
			System.out.printf("서버 : %s", message);
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (socket != null) {
				socket.close();
			}
		}

	}

}
