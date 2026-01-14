package chapter02;

import java.util.Scanner;

public class Example12 {

	public static void main(String[] args) {
		/*
		 * 1. Scanner를 이용하여 100m 달리기 기록(초)을 입력받으세요. record
		 * 2. 기록에 따라 등급을 판정하세요.
		 *    - 12초 미만: "올림픽 선수급!" record < 12
		 *    - 15초 미만: "운동선수급!" record < 15
		 *    - 15초 이상: "일반인 수준" 
		 * 3. 입력받은 기록이 짝수인지 홀수인지도 판별하세요.
		 * 4. 두 개의 삼항연산자를 각각 사용하세요.
		 * 5. 출력 형식
		 *    등급: 올림픽 선수급!
		 *    기록 분석: 짝수 기록입니다.
		 */

		Scanner scan=new Scanner(System.in);
		
		System.out.print("기록(초): ");
		int record = scan.nextInt();
		
		String level = record < 12 ? "올림픽 선수급!" : 
					  (record < 15 ? "운동선수급!" : "일반인 수준");
		System.out.println("등급: " + level);
		
		String evenOdd = (record % 2 == 0) ? "짝수 기록입니다." : "홀수 기록입니다.";
		System.out.println("기록 분석: " + evenOdd);
		
		
		
	}

}
