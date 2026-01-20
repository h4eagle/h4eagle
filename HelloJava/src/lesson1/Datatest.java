package lesson1;

public class Datatest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		byte a = 10;
		a = 20;
		System.out.println("a = " + a);

		short b = 1000;
		System.out.println("b = " + b);
		//var는 대입하는 값이 명확할 때
		var c = 1;
		System.out.println("c = " + c);

		var d = 1000L;
		System.out.println("d = " + d);

		float e  = 1.111111111111111111f;
		System.out.println("e = " + e);

		double f = 1.111111111111111111;//걍 double 사용
		System.out.println("f = " + f);

		char g = '강';
		System.out.println(g);

		var h = true;
		System.out.println(h);

		var str1 = "class number one";
		System.out.println("문자열 출력: " + str1);

		long kk = 1000;
		double kkk = (double)kk;
		double dd = 1.1f;
		int kk2 = (int)kk;

		char A = 'A';
		int AA = (int)A;
		System.out.println(AA);
	}

}
