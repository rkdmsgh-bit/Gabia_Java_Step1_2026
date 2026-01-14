package chapter02;

public class Example01 {

	public static void main(String[] args) {
		// 534개의 책(books)을 학생(students) 30명에게 똑같은 갯수로 나눠줄 때,
		// 학생당 몇개씩 가지고, 최종적으로 몇개 남는지 구해보기
		
		int books=534;
		int students=30;
		
		double a=books/students;
		float b=books%students;
		
		System.out.println("학생당: " + a+"개");
		System.out.println("남은갯수: " + b+"개");
		
		System.out.println("-------------------");
		
		// 학생당 한 명이 가지는 색의 수
		int booksPerStudent = books / students;
		System.out.println(booksPerStudent);
		
		//남은 책의 수
		int bookleft = 24;
		System.out.println(bookleft);
		
		
		

	}

}
