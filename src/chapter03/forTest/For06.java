package chapter03.forTest;

public class For06 {

	public static void main(String[] args) {
		// 1에서부터 100까지의 수 중에서 3의 배수를 찾아 합을 계산하세요
		
		int n;
		int total=0;
		
		for(n=1;n<=100;n++) {
			if(n%3!=0) {
				continue;
			}//if
			System.out.print(n+" ");
			total+=n;
		}//for
		System.out.println();
		System.out.println("1부터 100까지의 수 중에서 3의 배수의 합: "+total);
		
		System.out.println("----------------");
		
		
		
	}//main

}//class
