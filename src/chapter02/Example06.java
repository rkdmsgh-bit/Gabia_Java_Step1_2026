package chapter02;

import java.util.Scanner;

public class Example06 {

	public static void main(String[] args) {
		// 한 자릿수 숫자를 입력받아 (scan)
		// 숫자가 짝수인지 홀수인지 출력하는 프로그램(삼항 연산자 사용)
		
		Scanner scan=new Scanner(System.in);
		System.out.print("한 자릿수 숫자 입력: ");
		int num=scan.nextInt();
		
				
		String num1;
		num1=num % 2 == 0? "짝수" : "홀수";
		System.out.println(num1);
		
		//String result=(number % 2 == 0)? "짝수" : "홀수";
		//System.out.println(result);


				

	}

}
