package lesson3;

import java.util.Scanner;

public class MethodTest {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		System.out.println("숫자 처음으로 더할 거 입력");
		int num1 = scan.nextInt();
		System.out.println("다음");
		int num2 = scan.nextInt();
	    int result = sum(num1,num2);
	    System.out.println(result	);
	}

	public static int sum(int a, int b) {
		int result=a+b;
		return result;
	}

}
