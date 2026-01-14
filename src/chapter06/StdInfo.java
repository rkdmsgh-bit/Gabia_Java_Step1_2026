package chapter06;

public class StdInfo {
	
	//멤버변수
	public String studentName;
	public int grade;
	public int money;
	
	//생성자
	
	//생성자 오버로딩(studentName, money)
	public StdInfo(String studentName, int money) {
		this.studentName = studentName;
		this.money = money;
	}
	
	//버스
	public void takeBus(Bus bus) {
		bus.take(1400); // 버스회사 수입
		this.money -= 1400; // 학생의 지출
	}
	
	public void takeSubway(Subway subway) {
		subway.take(1800);
		this.money -= 1800;
		
	}
	
	//잔액출력
	public void ShowInfo() {
		System.out.println(studentName + "님의 잔액은 " + money + "원 입니다.");
	}
	
	
}
