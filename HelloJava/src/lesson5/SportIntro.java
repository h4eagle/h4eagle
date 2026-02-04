package lesson5;

public class SportIntro {

	public static void main(String[] args) {
		Sport<String> sport = new SportTest();
		sport.intro("A ");

		Sport<Integer> sport3 = new KKK();
		sport3.intro(2);
		//implement할 객체(null)만 있으면 된다.

	}

}
