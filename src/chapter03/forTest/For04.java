package chapter03.forTest;

public class For04 {

	public static void main(String[] args) {
		
		System.out.println("===0부터 100까지의 수중 홀수의 합을 출력===");
		
		int num;
		int total=0;
		
		for(num=1;num<=100;num++) {
			if(num%2==0) {
				continue; //그냥 가세요(무시)
			}
			System.out.print(num+" ");
			total+=num; //total= total+num
		}//for
		
		System.out.println();
		System.out.println("0부터 100까지의 수중 홀수의 합을 출력: "+total);
		
		System.out.println("---------------------------");
		
		int n;
		int sum=0;
		
		for(n=1;n<=100;n+=2) {
			System.out.print(n+" ");
			sum+=n;
		}
		
		System.out.println("0부터 100까지의 수중 홀수의 합을 출력: "+sum);
		
		System.out.println("---------------------------");
		
		int n2;
		int hap=0;
		
		for(n2=1;n2<=100;n2++) {
				if(n2%2==1) {
					hap+=n2;
				}//if
			}//for
			System.out.print(n2+" ");
			hap+=n2; //hap=hap+n2
		
		System.out.println();
		System.out.println("0부터 100까지의 수중 홀수의 합을 출력: "+hap);
		
		
		
		
		
	}//main

}//class
