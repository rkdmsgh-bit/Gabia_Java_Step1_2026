package chapter02;

import java.util.Scanner;

public class Example11 {

	public static void main(String[] args) {
		/*
		 * 1. Scanner를 이용하여 나이를 입력받으세요. age
		 * 2. 나이에 따라 관람 가능한 영화 등급을 판정하세요. 
		 *    - 19세 이상: "청소년 관람불가 영화 가능"
		 *    - 15세 이상 19세 미만: "15세 이상 영화 가능"
		 *    - 15세 미만: "전체 관람가 영화만 가능"
		 * 3. 중첩 삼항연산자를 사용하세요.
		 * 4. 추가로 성인인지(19세 이상) 판별하는 boolean 변수를 만드세요.
		 */
		
		Scanner scan=new Scanner(System.in);
		
		System.out.print("나이를 입력하세요: ");
		int age = scan.nextInt();
		
		//성인 여부 판별
		boolean isAdult = age >= 19;
		
		//중첩 삼항연산자로 등급 판정
		String rating = isAdult ? "청소년 관람불가 영화 가능" : 
				age >= 15 ? "15세 이상 영화 가능" : 
				"전체 관람가 영화만 가능";
		
		
			
		System.out.println("등급: " + rating);
		System.out.println("성인여부: " + (isAdult ? "성인" : "미성년자"));
		
	
		
		
		
		
	}

}
