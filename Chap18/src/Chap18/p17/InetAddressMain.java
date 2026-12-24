package Chap18.p17;

import java.io.IOException;
import java.net.InetAddress;
import java.util.Arrays;

public class InetAddressMain {

	public static void main(String[] args) throws IOException {
		// InetAddress : IP주소의 모든 정보를 가지고 있는 클래스
		// 1. 도메인명으로 ip 정보 가져오기
		InetAddress ia1 = InetAddress.getByName("www.naver.com");
		InetAddress ia2 = InetAddress.getByName("www.google.com");
		System.out.printf("%s \n", ia1.toString());
		System.out.printf("%s \n", ia2.toString());

		// 2. 자신의 컴퓨터 ip 주소 확인
		InetAddress ia3 = InetAddress.getLocalHost();
		System.out.printf("%s \n", ia3.toString());

		// 3. 자신의 컴퓨터 LoopBack(로컬호스트주소 : LocalHost = 127.0.0.1)
		InetAddress ia4 = InetAddress.getLoopbackAddress();
		System.out.printf("%s \n", ia4.toString());
		// 4. 대표적인 회사의 웹서버 전체 체크
		InetAddress[] iaArray = InetAddress.getAllByName("www.naver.com");
		for (InetAddress inetAddress : iaArray) {
			System.out.printf("%s \n", inetAddress.toString());
		}
		
		// 5. InetAddress 네이버 ia1 객체를 가지고 회사 정보 가져오기
		byte[] byteArray = ia1.getAddress();
		System.out.printf("%s\n", Arrays.toString(byteArray));
		System.out.printf("%s\n", ia1.getHostAddress());
		System.out.printf("%s\n", ia1.getHostName());
		System.out.printf("네이버 1초 접근 가능 여부 %b\n", ia1.isReachable(1000));
		System.out.printf("구글 1초 접근 가능 여부 %b\n", ia2.isReachable(1000));
		System.out.printf("네이버 루프백 주소 여부 %b\n", ia1.isLoopbackAddress());
		System.out.printf("네이버 멀티캐스트 주소 여부 %b\n", ia1.isMulticastAddress());
		
		// 6. InetAddress 객체 생성 -> 루프백 주소를 갖는 InetAddress 생성
		InetAddress ia5 = InetAddress.getByAddress(new byte[] {127,0,0,1});
		System.out.printf("로컬 ia5 루프백 주소 여부%b\n", ia5.isLoopbackAddress());
	}

}
