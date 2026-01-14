package chapter06;

import java.util.Scanner;

public class UpDownMain_10 {

	public static void main(String[] args) {
		
		int select;
		String check = "정답";

		// 객체생성
		UpDown updown = new UpDown();
		Scanner scan = new Scanner(System.in);
		
		
		
		
		while(true) {
			System.out.print("숫자를 입력하세요: ");
			select = Integer.parseInt(scan.nextLine());
			updown.game(select);
			if(check.equals(updown.input)) {
				break;
			}
		}
		
		
		

	}

}
