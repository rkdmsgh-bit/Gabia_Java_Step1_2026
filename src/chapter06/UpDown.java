package chapter06;

import java.util.Scanner;

public class UpDown {
	
	//멤버변수
	public String input = "실패";
	public int answer = (int)(Math.random()*50)+1;
	public int count;
	
	//생성자
	public UpDown() {
		
	}
	
	//생성자 오버로드
	public UpDown(int answer) {
		this.answer = answer;
	}
	
	//메서드
	public void game(int num) {
			count++;
			if(num>answer) {
				System.out.println("DOWN!");
			}else if(num<answer) {
				System.out.println("UP!");
			}else if (num == answer) {
				System.out.println(count + "회 만에 정답입니다!");
				input = "정답";
			}
			
		
		
	}
	

}
