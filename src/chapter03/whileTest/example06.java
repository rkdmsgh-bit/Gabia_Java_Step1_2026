package chapter03.whileTest;

import java.awt.DefaultFocusTraversalPolicy;
import java.util.Scanner;

public class example06 {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		boolean run = true;
		int choice, count, temperature, size, dessert;
		String menu;
		int totalPrice = 0;
		int totalPrice1 = 0;

		while (run) {
			System.out.println("╔═══════════════════════════════════════╗");
			System.out.println("║           스마트 카페 주문 시스템           	║");
			System.out.println("╚═══════════════════════════════════════╝");
			System.out.println("1. 커피 주문 | 2. 디저트 주문 | 3. 영수증 출력 | 4. 종료");
			System.out.println("--------------------------------------------------");
			System.out.print("선택>>");

			choice = Integer.parseInt(scan.nextLine());

			if (choice == 1) {
				System.out.print("주문 수량: ");
				count = Integer.parseInt(scan.nextLine());

				System.out.print("온도 선택(1. HOT / 2.ICE) : ");
				temperature = Integer.parseInt(scan.nextLine());

				System.out.print("사이즈 (1.Regular / 2. Large) : ");
				size = Integer.parseInt(scan.nextLine());

				System.out.println();
				System.out.println("=== 커피 주문 내역 ===");

				int coffee = 1500;
				String a = "";
				if (temperature == 1) {
					a = "HOT";
				} else if (temperature == 2) {
					a = "ICE";
					coffee+=500;
				} else {
					System.out.println("잘못된 온도 선택");
				}

				String b = "";
				if (size == 1) {
					b = "Regualr";
				} else if (size == 2) {
					b = "Large";
					coffee+=500;
				} else {
					System.out.println("잘못된 사이즈 선택");
				}

				for (int i = 1; i <= count; i++) {
					totalPrice = i * coffee;

					System.out.println(i + ". " + a + "아메리카노" + "(" + b + ")=" + coffee + "원");

				}

				System.out.println("총 금액: " + totalPrice + "원");

			} else if (choice == 2) {
				System.out.print("주문 수량: ");
				count = Integer.parseInt(scan.nextLine());
				System.out.print("디저트 선택(1. cake / 2. cookie / 3.makarong) : ");
				dessert = Integer.parseInt(scan.nextLine());

				System.out.println();
				System.out.println("=== 디저트 주문 내역 ===");

				for (int i = 1; i <= count; i++) {
					if (dessert == 1) {
						menu = "cake🍰";
						int b = 10000;
						totalPrice1 = count * b;
						System.out.println(i + ". " + menu + "=" + b + "원");
					} else if (dessert == 2) {
						menu = "cookie🍪";
						int d = 4000;
						totalPrice1 = count * d;
						System.out.println(i + ". " + menu + "=" + d + "원");
					} else if (dessert == 3) {
						menu = "makarong🧁";
						int e = 5000;
						totalPrice1 = count * e;
						System.out.println(i + ". " + menu + "=" + e + "원");
					} else {

						System.out.println("없는 메뉴입니다! \n");
					}

				}

				if (count >= 3) {
					int discount = (int) (totalPrice1 * 0.1); // 10% 할인
					System.out.println("3개 이상 구매 할인! - " + discount + "원");
					totalPrice1 -= discount;

				}

				System.out.println("총 금액: " + totalPrice1 + "원");
			} else if (choice == 3) {
				int total = totalPrice + totalPrice1;
				System.out.println("╔═══════════════════════════════════════╗");
				System.out.println("║        	📜 영 수 증 📜	 	║");
				System.out.println("╠═══════════════════════════════════════╣");
				System.out.println("║		커피 총 금액 : " + totalPrice + "	║");
				System.out.println("║		디저트 총 금액 : " + totalPrice + "	║");
				System.out.println("║		전체 주문 금액 : " + total + "		║");
				System.out.println("║		스마트 카페에서 구매해주셔서 감사합니다!		║");
				System.out.println("╚═══════════════════════════════════════╝\n");

			} else if (choice == 4) {
				run = false;
			} else {
				System.out.println("숫자를 다시 입력하세요");
			}
			System.out.println("프로그램 종료");

		}

	}// m

}// c