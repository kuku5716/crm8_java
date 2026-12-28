package exampleTest.chapter09.model;

import java.util.Objects;

public class Music implements Comparable<Music> {
	//멤변
	private String title;
	private String singer;
	public int rank;
	
	//생성자(디생,매생,this통합,부모생성자책임), (static블럭)
	public Music() {
		this(null, null);
	}

	public Music(String title, String singer) {
		this.title = title;
		this.singer = singer;
	}

	//멤함(인멤함,정멤함,추함,연산,겟터,셋터,오버라이딩(equals,hashcode,toString))
	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}
	public String getSinger() {
		return singer;
	}

	public void setSinger(String singer) {
		this.singer = singer;
	}
	
	public int getRank() {
		return rank;
	}
	
	public void setRank(int rank) {
		this.rank = rank;
	}
	@Override
	public int hashCode() {
		return Objects.hash(title, singer);
	}
	
	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Music)) {
			return false;
		}
		Music music = (Music) obj;
		return this.title.equals(music.title) && this.singer.equals(music.singer);
	}

	@Override
	public int compareTo(Music m) {
		int result = this.title.compareTo(m.title); 
		if (result != 0) {
			return result;
		}
		return this.singer.compareTo(m.singer);
	}
	
	@Override
	public String toString() {
		return "[" + title + ", " + singer + rank + "]";
	}
}
