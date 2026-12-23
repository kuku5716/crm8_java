package exampleTest.chapter08.controller;

import java.util.ArrayList;
import java.util.List;

import exampleTest.chapter08.model.Book;

public class BookController {
	// 멤변
	private List<Book> ls;
	public static final int CUT_LINE = 30;
	// 생성자
	public BookController() {
		ls = new ArrayList<Book>();
	}
	// 멤버함수(겟터)
	public List<Book> getLs() {
		return ls;
	}
	// 멤버함수(뷰 요청 -> 데이터를 가지고 연산 -> 뷰 리턴)
	// 도서 정보 로드 요청
	public void bookLoad() {
		ls.add(new Book(1, "자바정석", "IT", 45));
		ls.add(new Book(2, "혼공C언어", "IT", 15));
		ls.add(new Book(3, "피프티피플", "소설", 50));
		ls.add(new Book(4, "꿈백화점", "소설", 35));
		ls.add(new Book(5, "삼국지", "역사", 10));
		ls.add(new Book(6, "우리자바", "IT", 10));
	}
	// 도서 대출 정보 총계 요청
	public int bookRentTotal() {
		int total = 0;
		for (Book book : ls) {
			total = book.getRentCount() + total;
		}
		return total;
	}
	public double bookRentAvg() {
		return (double) this.bookRentTotal() / ls.size();
	}
	// 도서 등급 요청
	public String[] bookGrade() {
		String[] gradeArray = new String[ls.size()];
		for (int i = 0; i < ls.size(); i++) {
			Book book = ls.get(i);
			if (book.getRentCount() >= CUT_LINE) {
				gradeArray[i] = String.format("%s 도서는 Best Seller", book.getTitle());
			} else {
				gradeArray[i] = String.format("%s 도서는 일반도서", book.getTitle());
			}
		}
		return gradeArray;
	}
	// 도서 검색 요청
	public List<Book> bookSearch(String title) {
		List<Book> searchList = new ArrayList<Book>();
		for (Book book : ls) {
			if (book.getTitle().contains(title)) {
				searchList.add(book);
			}
		}
		return searchList;
		
	}
}
