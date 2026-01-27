package lesson2;

import java.util.Scanner;

public class Bmi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		System.out.print("키 입력?");
		var height1 = scan.nextInt();
		var height2 = height1*0.01;
		System.out.print("몸무게 입력?");
		var weight = scan.nextDouble();
		var Bmi = weight/(height2*height2);
		
		System.out.println("당신의 체질량 지수는 "+ Bmi +"입니다.");

	}

}
