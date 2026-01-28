package lesson4;

import java.util.Scanner;

public class CircleTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner(System.in);
		System.out.println("반지름 입력");
		double r = scan.nextDouble();

		Circle circle = new Circle(r);
		
		circle.showArea();

	}

}
