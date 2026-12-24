package Chap18.p41;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.Socket;

public class ClientSocketMain {

	public static void main(String[] args) throws IOException {
		Socket socket = null;
		BufferedInputStream bis = null;
		// 1. 클라이언트 소켓(전화기) 제작
		
		System.out.printf("<<클라이언트>>\n");
		try {
			socket = new Socket("192.168.0.86",10000);
			System.out.printf("상대방 서버와 접속 성공\n");
			System.out.printf("서버 주소 : %s, 포트번호 : %d \n", socket.getInetAddress(), socket.getPort());
			
			// 2. 송수화기 제작
			// 수화기(네트워크 속도 차이로 인해 버퍼링 설치)
			DataInputStream dis = new DataInputStream(new BufferedInputStream(socket.getInputStream()));
			// 송화기(네트워크 속도 차이로 인해 버퍼링 설치)
			DataOutputStream dos = new DataOutputStream(new BufferedOutputStream(socket.getOutputStream()));
			
			// 3. 파일 전송
			// 전송하려는 파일 객체
			File file = new File("src/Chap18/p41/GOAT.jpg");
			// 해당 파일을 inputStream(byte 단위로 읽어오는 것), reader(char 단위로 읽어오는 것)
			bis = new BufferedInputStream(new FileInputStream(file));
			// 서버에 파일 이름 전송
			dos.writeUTF(file.getName());
			dos.flush();
			System.out.printf("서버에 파일 전송 : %s \n", file.getName());
			// 서버에 파일 내용 전송(버퍼 사이즈를 2048로 설정)
			byte[] data = new byte[2048];
			int length = 0;
			// 파일 정보를 한 번에 2048바이트만큼 read
			length = bis.read(data);
			// length가 -1이면 더이상 읽을 내용이 없다
			while (length != -1) {
				dos.writeInt(length);
				// [2048]에서 0번째 위치부터 읽는 length길이까지 보냄
				dos.write(data, 0, length);
				dos.flush();
				length = bis.read(data);
			}
			// 파일 전체 내용을 다 보내면 서버에 -1 값을 전송
			dos.writeInt(-1);
			dos.flush();
			
			// 4. 서버에서 파일 전송 완료를 read
			String str = dis.readUTF();			
			System.out.printf("%s\n", str);
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (socket != null) {
				socket.close();
			}
			if (bis != null) {
				bis.close();
			}
		}
		System.out.println("프로그램 종료");
	}

}
