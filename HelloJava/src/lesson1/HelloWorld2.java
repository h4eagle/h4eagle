package lesson1;

import java.util.Scanner;

public class HelloWorld2 {

	public static void main(String[] args) {
		// 사용자로부터 입력받기
		Scanner scan = new Scanner(System.in);
		System.out.println("좋아하는 숫자를 입력");
		var number  = scan.nextInt();
		System.out.println("입력하신 숫자는" + number);
	

	}

}
