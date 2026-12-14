package Chap13.p21;

public class ButtonMain {

	public static void main(String[] args) {
		// Button 객체 생성 후 click() 함수 실행
		Button button = new Button(null);
		
		Button.OnClickListener b = new Button.OnClickListener() {
			
			@Override
			public void onClick() {
				System.out.printf("오버라이딩된 onClick()함수");
				
			}
		};
//		button.setOcl(b);
		button.setOcl(new Button.OnClickListener() {
			
			@Override
			public void onClick() {
				System.out.printf("오버라이딩된 onClick()함수2");
				
			}
		});
		
		button.click();
	}

}
