package chapter06;

public class StudentMain {

	public static void main(String[] args) {
		
		
		// 기본생성자를 이용한 student1 객체생성
		Student_07 student1 = new Student_07();
		//이름 주소를 입력하고 출력(showSeudentInfo)
		student1.studentName = "가은호";
		student1.address = "부평";
		student1.showSeudentInfo();
		
		
		
		System.out.println();
		//생성자를 이용한 초기화 student2
		Student_07 student2 = new Student_07("가은호", "부평");
		//출력(showSeudentInfo)
		student2.showSeudentInfo();
		
		
		
		System.out.println();
		//getter/setter를 이용한 초기화 student3
		Student_07 student3 = new Student_07();
		student3.setStudentName("가은호");
		student3.setAddress("부평");
		//출력(showSeudentInfo)
		student3.showSeudentInfo();
		System.out.println();
		//getStudentName / getAddress
		System.out.println(student3.getStudentName());
		System.out.println(student3.getAddress());
		
		
		
	}

}
