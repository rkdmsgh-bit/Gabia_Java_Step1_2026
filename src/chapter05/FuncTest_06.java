package chapter05;

import java.util.Scanner;

public class FuncTest_06 {

	public static String Edustep(int edu) { //값이 들어있지 않은 매개변수 -> 가 매개변수
		
		String step="";
		
		switch (edu) {
		case 1: 
			step="초급";
			System.out.println("현재 수업 단계는 "+step+" 단게입니다.");
			break;
		case 2:
			step="중급";
			System.out.println("현재 수업 단계는 "+step+" 단게입니다.");
			break;
		case 3:
			step="고급";
			System.out.println("현재 수업 단계는 "+step+" 단게입니다.");
			break;
		case 4:
			step="특급";
			System.out.println("현재 수업 단계는 "+step+" 단게입니다.");
			break;
		default:
			System.out.println("잘못 입력하셨습니다.");
			
		}//switch
		
		
		//------------------------------
		return step;
	
	}//Edustep
	
	
	public static void main(String[] args) {
		
		// 매개변수를 Scanner로 입력 받아서 사용 number
		
		Scanner scan = new Scanner(System.in);
		System.out.print("단계를 입력하세요: ");
		int number = scan.nextInt();
		
		String step=Edustep(number); //실제 값이 들어있는 매개변수 -> 실 매개변수
		
	}

}
