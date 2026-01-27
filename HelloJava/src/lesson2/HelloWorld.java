package lesson2;

import java.util.Scanner;

public class HelloWorld {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.print("첫번째 수를 입력하세요.");
		Scanner scan = new Scanner(System.in);
		var num1 = scan.nextDouble();
		System.out.print("두번째 수를 입력하세요.");
		var num2 = scan.nextInt();
		var result = num1 * num2;

		System.out.print("입력하신 두 수의 곱은 " +result+"입니다.");
	}
}
