package chapter03.whileTest;

import java.util.Scanner;

import javax.swing.JOptionPane;

public class example03 {

	public static void main(String[] args) {
		
		boolean run=true; //sw
		int balace=0; //예금(+), 출금(-)
		
		Scanner scan=new Scanner(System.in);
		
		while(run) {
			System.out.println("-------------------------------------");
			System.out.println("1.예금 | 2.출금 | 3.잔고 | 4.종료");
			System.out.println("-------------------------------------");
			System.out.print("선택> ");
			
			//nextLine()로 받으면 엔터로 발생되는 줄을 무시
			int number=Integer.parseInt(scan.nextLine());
			//nextInt()로 받으면 number에 입력되고 엔터를 입력하는 순간 한줄이 버퍼에 담김
			//이후에 scan.nextLine()을 사용하면 버퍼희 한줄을 가져와서 에러 발생
			
			
			
			switch (number) {
			case 1: {
				System.out.print("예금할 금액을 입력해주세요> ");
				int money=Integer.parseInt(scan.nextLine());
				balace+=money;
				System.out.println("예금된 금액> "+money);
				System.err.println("예금후 잔액> "+balace);
				System.out.println();
				break;
			}
			case 2: {
				System.out.print("출금할 금액을 입력해주세요> ");
				int money=Integer.parseInt(scan.nextLine());
				balace-=money;
				System.out.println("출금한 금액> "+money);
				System.err.println("출금후 잔액> "+balace);
				System.out.println();
				break;
			}
			case 3: {
				System.err.println("잔고> "+balace);
				System.out.println();
				break;
			}
			case 4: {
				System.err.print("종료");
				System.out.println();
				run=false;
				break;
			}
			
			}//switch

		}//while
		
	}//main

}//class
