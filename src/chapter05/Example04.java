package chapter05;

public class Example04 {
	
	//총점을 구한 후 평균을 구하여 리턴하기
	
	public double calculateAverage(int[] num) {
		
		int total = 0;
		
		for(int i=0;i<num.length;i++) {
			total += num[i];
		}
		System.out.println("합계: " + total);
		double avg = (double)total/num.length;
		
		return avg;
		
	}

	public static void main(String[] args) {

		Example04 calculator = new Example04();

		int[] numbers = { 5, 10, 15, 20, 25 };
		double average = calculator.calculateAverage(numbers);
		System.out.println("배열의 평균: " + average);

	}

}
