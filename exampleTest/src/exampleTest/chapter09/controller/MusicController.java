package exampleTest.chapter09.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import exampleTest.chapter09.model.Music;

public class MusicController {
	//멤변
	private List<Music> ls;
	//생성자
	public MusicController() {
		this.ls = new ArrayList<Music>();
	}
	//멤함(겟터, 셋터)
	public List<Music> getLs() {
		return ls;
	}
	
	//멤함(연산)
	// 1. 마지막 위치에 곡 추가
	public void insertLastMusic(String title, String singer) {
		if (title == null || singer == null
				|| title.trim().length() == 0 || singer.trim().length() == 0) {
			System.out.println("노래 제목과 가수를 올바르게 입력");
			return;
		}
		Music music = new Music(title, singer);
		for (Music music_ : ls) {
			if (music_.equals(music) == true) {
				System.out.println("노래 제목과 가수가 중복된 데이터 존재");
				return;
			}
		}
		ls.add(music);
		System.out.println("추가 성공!");
	}
	// 2. 첫 위치에 곡 추가
	public void insertFirstMusic(String title, String singer) {
		if (title == null || singer == null
				|| title.trim().length() == 0 || singer.trim().length() == 0) {
			System.out.println("노래 제목과 가수를 올바르게 입력");
			return;
		}
		Music music = new Music(title, singer);
		for (Music music_ : ls) {
			if (music_.equals(music) == true) {
				System.out.println("노래 제목과 가수가 중복된 데이터 존재");
				return;
			}
		}
		ls.add(0, music);
		System.out.println("입력성공");
	}
	// 4. 특정 곡 검색
	public List<Music> findTitleMusic(String title){
		if (title == null || title.trim().length() == 0) {
			System.out.println("곡 잘못 입력");
			return null;
		}
		List<Music> findMusicList = new ArrayList<Music>();
		boolean findFlag = false;
		for (Music music : ls) {
			if(music.getTitle().equals(title)) {
				findMusicList.add(music);
				findFlag = true;
			}
		} 
		if (findFlag == false) {
			return null;
		}
		return findMusicList;
	}
	// 5. 특정 곡 삭제
	public String deleteTitleMusic(String title) {
		if (title == null || title.trim().length() == 0) {
			return new String ("삭제할 노래 제목 재입력");
		}
		for (Music music : ls) {
			if (music.getTitle().equals(title)) {
				ls.remove(music);
				return String.format("%s 노래 삭제 성공", title);
			}
		}
		return "삭제할 노래 제목이 없음";
	}
	// 6. 특정 곡 수정
	public String modifyTitleMusic(String title, String modifyTitle) {
		if (title == null || title.trim().length() == 0 || 
					modifyTitle == null || modifyTitle.trim().length() == 0) {
			return new String ("찾을 노래 제목과 수정할 노래 제목 재입력");
		}
		
		for (Music music : ls) {
			if (music.getTitle().equals(title)) {
				music.setTitle(modifyTitle);
				return String.format("%s를 %s로 수정 완료", title, modifyTitle);
			}
		}
		return String.format("%s 제목 없음", title);
	}
	// 7. 곡명 오름차순 정렬
	public List<Music> ascendingTitleMusic() {
		Collections.sort(ls);
		int rank = 0;
		for (Music music : ls) {
			music.setRank(++rank);
		}
		return ls;
	}
	// 8. 가수명 내림차순 정렬
	public List<Music> descendingTitleMusic() {
		Collections.sort(ls, new Comparator<Music>() {
			// 음수, 0, 양수
			@Override
			public int compare(Music m1, Music m2) {
				int result = m2.getSinger().compareTo(m1.getSinger());
				if(result != 0) {
					return result;
				}
				
				return m2.getTitle().compareTo(m1.getTitle());
			}
		});
		return ls;
	}
}
