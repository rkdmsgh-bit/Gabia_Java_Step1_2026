package chapter03.whileTest;

import java.util.Scanner;

public class WhileTest04 {

	public static void main(String[] args) {
		
		Scanner scan=new Scanner(System.in);
		
		while(true) {
			System.out.print("Java 교과목 점수를 입력하세요: ");
			int scr=scan.nextInt();
			
			if(scr>=60 && scr<=100) {
				System.out.println("합격");
				break;
			}else if (scr<60 && scr>=0) {
				System.out.println("불합격");
				break;
			}else {
				System.out.println("0~100까지의 점수만 입력 가능합니다.");
				break;
			}
			
			//if -> 60점 이상이면 합격 그밖에 불합격
			// 0이하 100초과시 "0~100까지의 점수만 입력 가능합니다.
		
		}//while
		
		System.out.println("프로그램 종료");

	}//main

}//class
