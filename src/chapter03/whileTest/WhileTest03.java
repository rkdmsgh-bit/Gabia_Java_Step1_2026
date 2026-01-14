package chapter03.whileTest;

public class WhileTest03 {

	public static void main(String[] args) {
		// 1부터 100까지의 합
		
		int i=1;
		int num=0;
		
		while(i<=100) {
			num+=i;
			i++;
		}//while
		System.out.println("1부터 100까지의 합: "+num);
	}//main

}//class
