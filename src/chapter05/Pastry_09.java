package chapter05;

import java.util.Scanner;

public class Pastry_09 {
	
	//멤버변수
	
	//생성자 생략
	/*
	public Pastry_09() {// TODO Auto-generated constructor stub}
	*/
	
	//메서드
	public void makeBread() {
		System.out.println("빵을 만듭니다.");
	}
	
	//Overload
	public void makeBread(int cnt) {
		
		for(int i=0;i<cnt;i++) {
			System.out.println((i+1)+"번째 빵을 만들었습니다.");
		}
		System.out.println("요청하신 " + cnt + "개의 빵을 모두 만들었습니다.");
	}
	
	//Overload
	public void makeBread(int cnt, String name) {
	
		for(int i=0;i<cnt;i++) {
			System.out.println((i+1)+"번째 " + name + "빵을 만들었습니다.");
		}
		System.out.println("요청하신 " + cnt + "개의 "+ name + "빵을 모두 만들었습니다.");
	}
	
	//---------------------------------------------------
	
	void order() {
		
		boolean run=true;
		
		Scanner scan=new Scanner(System.in);
		
		
		while(run) {
			System.out.println("------------------------------------------");
			System.out.println("1. 빵 개수만 선택 | 2.빵 개수와 종류 선택 | 3.종료");
			System.out.println("------------------------------------------");
			System.out.print("선택>>");
			
			int num=Integer.parseInt(scan.nextLine()); //1. 2. 3
			
			switch (num) {
			case 1: 
				System.out.print("빵 개수 입력: ");
				int cnt1 = Integer.parseInt(scan.nextLine());
				makeBread(cnt1);
				break;
			case 2: 
				System.out.print("빵 개수 입력: ");
				int cnt2 = Integer.parseInt(scan.nextLine());
				System.out.print("종류 선택: ");
				String name = scan.nextLine();
				makeBread(cnt2, name);
				break;
			case 3: 
				System.out.println("종료를 선택하였습니다.");
				run = false;
				break;
			
			}//switch
			
		}//while
	}

}
