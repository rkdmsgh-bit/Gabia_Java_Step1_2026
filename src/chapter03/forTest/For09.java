package chapter03.forTest;

import java.util.jar.Attributes.Name;

public class For09 {

	public static void main(String[] args) {
		
		//#1
		int p=0;
		System.out.println("=== 연필 ===");
		for(int i=1;i<=5;i++) {
			p=i*500;
			System.out.println("연필 "+i+"개: "+p+"원");
		}//for
		System.out.println();
		
		int n=0;
		System.out.println("=== 공책 ===");
		for(int i=1;i<=5;i++) {
			n=i*1000;
			System.out.println("공책 "+i+"개: "+n+"원");
		}//for
		System.out.println();
		
		int e=0;
		System.out.println("=== 지우개 ===");
		for(int i=1;i<=5;i++) {
			e=i*300;
			System.out.println("지우개 "+i+"개: "+e+"원");
		}//for		
		
		System.out.println("------------------");
		
		
		//#2
		for(int item=1;item<=3;item++) { // 3가지 상품
			
			// 상품 종류 결정
			String name="";
			int price=0;
			
			if(item==1) {
				name="연필";
				price=500;
			}else if (item==2) {
				name="공책";
				price=1000;
			}else if (item==3) {
				name="지우개";
				price=300;
			}//if
			
			System.out.println("=== "+name+" ===");
			
			for(int j=1;j<=5;j++) {
				System.out.println(name+" "+j+"개: "+price*j+"원");
			}//in for
			System.out.println();
			
		}//out for

	}//main

}//class
