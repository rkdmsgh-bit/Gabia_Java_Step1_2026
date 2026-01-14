package chapter04;

public class EnhabcedForLoop_10 {

	public static void main(String[] args) {
		
		int numbers[] = { 10, 20, 30, 40 ,50 };
		
		//EnhabcedFor
		for(int n:numbers) {
			System.out.print(n+" ");
		}
		
		System.out.println();
		
		int num[] = { 5, 10, 15, 20, 25 };
		int sum = 0;
		
		//EnhabcedFor 누적값
		for(int n:num) {
			sum+=n;
			System.out.print(n+" ");
		}
		System.out.println("\n누적값: " +sum);
	}

}
