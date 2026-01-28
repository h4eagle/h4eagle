package lesson4;

import java.util.Scanner;

public class PhoneCalculate {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("폰 계산해드립니다.");
		System.out.print("폰 이름:");
		String name = scan.nextLine();
		System.out.print("출고가:");
		int value = scan.nextInt();
		System.out.print("할부 개월:");
		int month = scan.nextInt();
		System.out.print("할부 수수료(%):");
		double fee = scan.nextDouble();

		Phone cal = new Phone(name,value, month, fee);
		cal.calculation();
	}

}
