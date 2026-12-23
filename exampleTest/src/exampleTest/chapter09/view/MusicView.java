package exampleTest.chapter09.view;

import java.util.Scanner;

import exampleTest.chapter09.controller.MusicController;

public class MusicView {
	private MusicController mc;
	private Scanner scan;
	
	public MusicView() {
		mc = new MusicController();
		scan = new Scanner(System.in);
	}
	
	public void musicMenu() {
		boolean exitFlag = false;
		while (!exitFlag) {
			System.out.printf("1. 마지막 위치에 곡 추가 \n2. 첫 위치에 곡 추가 \n3. 전체 곡 목록 출력 \n4. 특정 곡 검색 \n5. 특정 곡 정보 수정 \n6.곡명 오름차순 정렬 \n7. 가수명 내림차순 정렬 \n8. 종료\n>>");
			int no = Integer.parseInt(scan.nextLine());
			switch (no) {
			case 1:
				System.out.printf("1. 마지막 위치에 곡 추가 \n");
				break;
			case 2:
				System.out.printf("2. 첫 위치에 곡 추가 \n");
				break;
			case 3:
				System.out.printf("3. 전체 곡 목록 출력\n");
				break;
			case 4:
				System.out.printf("4. 특정 곡 검색 \n");
				break;
			case 5:
				System.out.printf("5. 특정 곡 정보 수정 \n");
				break;
			case 6:
				System.out.printf("6. 곡명 오름차순 정렬 \n");
				break;
			case 7:
				System.out.printf("7. 가수명 내림차순 정렬 \n");
				break;
			case 8:
				exitFlag = true;
				if (scan != null) {
					scan.close();
				} 
				break;
			default:
				System.out.printf("올바른 번호 선택 \n");
				break;
			}
		}
	}
}
