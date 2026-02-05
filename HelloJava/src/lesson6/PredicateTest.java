package lesson6;

import java.util.function.Predicate;

public class PredicateTest {
	//Predicate >  test 사용
	public static void main(String[] args) {
		Predicate<Integer> even = x -> x%2==0;

		System.out.println(even.test(32));
		System.out.println(even.test(31));

	}

}
