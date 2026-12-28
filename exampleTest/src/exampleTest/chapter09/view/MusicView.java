package exampleTest.chapter09.view;

import java.util.List;
import java.util.Scanner;

import exampleTest.chapter09.controller.MusicController;
import exampleTest.chapter09.model.Music;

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
			System.out.printf("1. 마지막 위치에 곡 추가 \n2. 첫 위치에 곡 추가 \n3. 전체 곡 목록 출력 \n4. 특정 곡 검색 \n5. 특정 곡 삭제 \n6. 특정 곡 정보 수정 \n7. 곡명 오름차순 정렬 \n8. 가수명 내림차순 정렬 \n9. 종료\n>>");
			int no = Integer.parseInt(scan.nextLine());
			switch (no) {
			case 1:
				System.out.printf("1. 마지막 위치에 곡 추가=== \n");
				insertLastMusic();
				break;
			case 2:
				System.out.printf("2. 첫 위치에 곡 추가=== \n");
				insertFirstMusic();
				break;
			case 3:
				System.out.printf("3. 전체 곡 목록 출력===\n");
				printAllMusic();
				break;
			case 4:
				System.out.printf("4. 특정 곡 검색=== \n");
				findTitleMusic();
				break;
			case 5:
				System.out.printf("5. 특정 곡 삭제=== \n");
				deleteTitleMusic();
				break;
			case 6:
				System.out.printf("6. 특정 곡 정보 수정=== \n");
				modifyTitleMusic();
				break;
			case 7:
				System.out.printf("7. 곡명 오름차순 정렬=== \n");
				ascendingTitleMusic();
				break;
			case 8:
				System.out.printf("8. 가수명 내림차순 정렬=== \n");
				descendinigTitleMusic();
				break;
			case 9:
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

	// 1. 마지막 위치에 곡 추가
	private void insertLastMusic() {
		System.out.printf("title : ");
		String title = scan.nextLine();
		System.out.printf("singer : ");
		String singer = scan.nextLine();
		mc.insertLastMusic(title, singer);
	}
	// 2. 첫 위치에 곡 추가
	private void insertFirstMusic() {
		System.out.printf("title : ");
		String title = scan.nextLine();
		System.out.printf("singer : ");
		String singer = scan.nextLine();
		mc.insertFirstMusic(title, singer);
	}
	// 3. 전체 곡 목록 출력
	private void printAllMusic() {
		List<Music> ls = mc.getLs();
		for (Music music : ls) {
			System.out.println(music.toString());
		}
	}
	// 4. 특정 곡 검색
	private void findTitleMusic() {
		System.out.print("찾을 노래 제목 >>");
		String title = scan.nextLine();
		List<Music> findMusicList = mc.findTitleMusic(title);
		
		if(findMusicList == null) {
			System.out.println("잘못된 입력 / 곡 없음");
			return;
		}
		for (Music music : findMusicList) {
			System.out.println(music.toString());
			
		}
	}
	// 5. 특정 곡 삭제
	private void deleteTitleMusic() {
		System.out.print("삭제할 노래 제목 >>");
		String title = scan.nextLine();
		String returnMessage = mc.deleteTitleMusic(title);
		System.out.println(returnMessage);
	}
	// 6. 특정 곡 수정
	private void modifyTitleMusic() {
		System.out.print("찾을 노래 제목 >>");
		String title = scan.nextLine();
		System.out.print("수정할 노래 제목 >>");
		String modifyTitle= scan.nextLine();
		String message = mc.modifyTitleMusic(title, modifyTitle);
		System.out.println(message);
	}
	// 7. 곡명 오름차순 정렬
	private void ascendingTitleMusic() {
		List<Music> ls = mc.ascendingTitleMusic();
		for (Music music : ls) {
		System.out.println(music.toString());
		}
	}
	// 8. 가수명 내림차순 정렬
	private void descendinigTitleMusic() {
		List<Music> ls = mc.descendingTitleMusic();
		for (Music music : ls) {
			System.out.println(music.toString());
		}
	}
}
