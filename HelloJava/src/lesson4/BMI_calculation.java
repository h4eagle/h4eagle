package lesson4;

import java.util.Scanner;

public class BMI_calculation {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.print("키 입력: ");
		double height = scan.nextDouble();
		System.out.print("몸무게 입력: ");
		double weight = scan.nextDouble();

		BMI bmi = new BMI(height,weight);
		bmi.showBMI();

	}

}
