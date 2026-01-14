package chapter03.forTest;

public class For10 {

	public static void main(String[] args) {
		// 캐릭터 3명
		for(int line=1;line<=3;line++) {
			
			String c="";
			int gold=0;
			// 캐릭터 종류 결정
			if(line==1) {
				c="전사";
				gold=1000;
			}else if (line==2) {
				c="마법사";
				gold=1500;
			}else if (line==3) {
				c="궁수";
				gold=1200;
			}//if
			
			System.out.print("=== "+c+" ===");
			
			int total=0; //누적 골드
			
			System.out.println();
			
			// 1 -> 5 레벨업
			for(int level=1;level<=4;level++) {
				
				int nGold=gold*level;
				
				total+=nGold;
				int next=level+1;
				System.out.println("레벨 "+level+" -> "+next+": "
									+nGold+"골드, 누적: "+total+"골드");
			}//in for
			
			System.out.println(c+"총 획득 골드: "+total);
			System.out.println();
			
		}//out for
		
		System.out.println("게임 끝! 모험을 즐기세요!");

	}//main

}//class
