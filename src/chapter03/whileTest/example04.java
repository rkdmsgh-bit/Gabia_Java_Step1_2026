package chapter03.whileTest;

import java.util.Scanner;

public class example04 {

	public static void main(String[] args) {
		boolean run=true; //switch, 제어 플래그 패턴
		int save=0; // 예금(+), 출금(-)
		int money;
		int num;
		
		Scanner scan=new Scanner(System.in);
		
		while(run){
			
			System.out.println("-------------------------------------");
			System.out.println("1.예금 | 2.출금 | 3.잔액 | 4.종료");
			System.out.println("-------------------------------------");
			System.out.print("선택> ");
			
			// nextLine()로 받으면 엔터로 발생되는 줄을 무시
			num=scan.nextInt();
			//nextInt()로 받으면 정수만 num에 입력되고 엔터를 입력하는 순간 한줄이 버퍼에 담김
			//이후에 scan.nextLine()를 사용하면 버퍼의 한 줄을 가져와서 에러 발생
			
			
			if (num == 1) {
				System.out.println("입금을 선택하셨습니다.");
				System.out.println("현재 금액: "+save+"원");
				System.out.print("입금할 금액을 입력하세요: ");
				money = scan.nextInt();
				if(money<=0) {
					System.out.println("금액을 잘못 입력하셨습니다.");
				} else {
					save+=money;
				}
			}else if(num == 2) {
				System.out.println("출금을 선택하셨습니다.");
				System.out.println("현재 금액: "+save+"원");
				System.out.print("출금할 금액을 입력하세요: ");
				money = scan.nextInt();
				save-=money;
				System.out.println("출금 후 잔액은 "+save+"원 입니다");
				if(save<0) {
					System.out.println("잔액이 부족합니다.");
					save+=money;
				}
			
			}else if(num == 3) {
				System.out.println("잔액을 선택하셨습니다.");
				System.out.println("현재 금액: "+save+"원");
			}else if(num == 4) {
				System.out.println("종료를 선택하셨습니다.");
				run=false;
			}else {
				System.out.println("잘못된 서비스 번호를 선택하셨습니다.");
			}//if
			
		}//while
		System.out.println("시스템을 종료합니다");
	}//main

}//class
