package chapter05;

import javax.swing.JOptionPane;

public class FuncTest_02 {

	//메서드
	//int num1, int num2 => 매개변수
	public static void sum(int num1, int num2) {
		int sum = num1+num2;
		System.out.println("두 수의 합: " + sum);
	}
	
	//------------------------------------------------
	
	public static void main(String[] args) {
		
		int a, b;
		
		a=Integer.parseInt(JOptionPane.showInputDialog("값1"));//2
		b=Integer.parseInt(JOptionPane.showInputDialog("값1"));//3
		
		/*
		int sum = a+b;
		System.out.println("두 수의 합: " + sum);
		*/
		

		FuncTest_02 obj = new FuncTest_02();
		obj.sum(a, b);
	}

}
