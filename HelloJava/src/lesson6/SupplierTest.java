package lesson6;

import java.util.function.Supplier;

public class SupplierTest {
	// Supplier > get 사용
	public static void main(String[] args) {
		Supplier<Integer> rand = () ->(int) ((Math.random()*9)+1);

		System.out.println((rand.get()));

	}

}
