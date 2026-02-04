package lesson5;

public class KKK implements Sport<Integer> {

	@Override
	public void intro(Integer sunsu) {
		switch(sunsu) {
		case 1:
			System.out.println("1번 선수");
			break;
		case 2:
			System.out.println("2번 선수");
			break;
		default:
			System.out.println("모든 선수");
			break;
		}
	}

}
