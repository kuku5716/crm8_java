package exampleTest.chapter08.view;

import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import exampleTest.chapter08.controller.BookController;
import exampleTest.chapter08.model.Book;

public class BookView {
	// 멤버변수
	private BookController bc;
	private Scanner scan;
	
	// 생성자
	public BookView() {
		this.bc = new BookController();
		this.scan = new Scanner(System.in);
	}
	
	public void bookMenu() {
		boolean exitFlag = false;
		while (!exitFlag) {
			System.out.printf("1. 도서 로드, 2. 정보 출력, 3. 대여 통계, 4. 도서 등급. 5. 검색, 6. 종료\n");
			System.out.printf(">>");
			int no = Integer.parseInt(scan.nextLine());
			switch (no) {
			case 1:
				System.out.printf("1. 도서 로드\n");
				bc.bookLoad();
				break;
			case 2:
				System.out.printf("2. 정보 출력\n");
				bookPrint();
				break;
			case 3:
				System.out.printf("3. 대여 통계\n");
				bookTotalAvg();
				break;
			case 4:
				System.out.printf("4. 도서 등급\n");
				bookGradePrint();
				break;
			case 5:
				System.out.printf("5. 검색\n");
				bookSearch();
				break;
			case 6:
				System.out.printf("6. 종료\n");
				if(scan != null) {
					scan.close();
				}
				exitFlag = true;
				break;

			default:
				System.out.printf("번호선택 확인바람 \n");
				break;
			}
		}
	}



	// 2. 도서 정보 출력 요청
	public void bookPrint() {
		List<Book> ls = bc.getLs();
		if (ls.size() <= 0) {
			System.out.printf("도서 정보가 없습니다.\n");
			return;
		}
		for (Book book : ls) {
			System.out.printf("%s \n", book);
		}
	}
	// 3. 도서 대출 정보 요청
	private void bookTotalAvg() {
		int total = bc.bookRentTotal();
		double avg = bc.bookRentAvg();
		
		System.out.printf("전체 도서 대여 횟수 합계 : %d \n", total);
		System.out.printf("전체 도여 대여 횟수 평균 : %.1f \n", avg);
	}
	// 4. 도서 등급 요청
	private void bookGradePrint() {
		String[] gradeArray = bc.bookGrade();
		for (String string : gradeArray) {
			System.out.printf("%s\n", string);
		}
	}
	// 5. 도서 검색 요청
	private void bookSearch() {
		System.out.printf("검색할 책 이름  >> ");
		String title = scan.nextLine();
		List<Book> searchList = bc.bookSearch(title);
		if (searchList.size() <= 0) {
			System.out.printf("%s 책 정보 없음 \n", title);
			return;
		}
		for (Book book : searchList) {
			System.out.printf("%s \n",book);
		}
	}
	
	
	
}
