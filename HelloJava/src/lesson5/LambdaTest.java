package lesson5;


public class LambdaTest {

	public static void main(String[] args) {
		 Process process = (int a, int b) -> a+b;
		 int a2 =2000;
		 int b2 =1000;


		 System.out.println(process.process(a2, b2));

		 Process process2 = (int a, int b) -> a-b;
		 int a1=10;
		 int b1=2;
		 System.out.println(process2.process(a1, b1));
	}

}
