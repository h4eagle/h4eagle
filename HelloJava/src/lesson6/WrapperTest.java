package lesson6;

public class WrapperTest {

	public static void main(String[] args) {
		int money= 100;
		Integer money2 = 200;
		int sum = money + money2;
		System.out.println(sum);

		Boolean gender = null;
		boolean gender2 = false;

		if(gender==null) {
			System.out.println("성별미정");
		}

	}

}
