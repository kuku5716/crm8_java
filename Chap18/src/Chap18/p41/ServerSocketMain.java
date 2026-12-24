package Chap18.p41;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerSocketMain {

	public static void main(String[] args) throws IOException {
		ServerSocket serverSocket = null;
		Socket socket = null;
		BufferedOutputStream bos = null;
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
			
			// 4-1. 파일명 read
			String receiveFileName = dis.readUTF();
			System.out.printf("클라이언트로부터 파일명 수신 : %s \n", receiveFileName);
			
			// 4-2. 서버에 받은 파일명으로 파일 생성, 저장할 수 있도록 설정
			File file = new File("src/Chap18/p41/file_server/"+ receiveFileName);
			// 해당 파일을 outputtStream(byte 단위로 저장), writer(char 단위로 저장)
			bos = new BufferedOutputStream(new FileOutputStream(file));
			
			// 5. 읽어온 데이터를 파일에 저장
			byte[] data = new byte[2048];
			int length = dis.readInt();
			while (length != -1) {
				// 데이터를 사이즈만큼 읽는다
				dis.read(data, 0, length);
				// 데이터를 사이즈만큼 저장
				bos.write(data, 0, length);
				bos.flush();
				length = dis.readInt();
			}
			
			System.out.printf("클라이언트로부터 파일 수신 완료");
			// 6. 클라이언트에게 파일 전송 완료 메시지 전송
			dos.writeUTF("파일전송완료");
			dos.flush();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (serverSocket != null) {
				serverSocket.close();
			}
			if (socket != null) {
				socket.close();
			}
			if (bos != null) {
				bos.close();
			}
		}
		System.out.println("서버 프로그램 종료");
	}

}
