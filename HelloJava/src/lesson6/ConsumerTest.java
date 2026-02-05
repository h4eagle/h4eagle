package lesson6;

import java.util.function.Consumer;

public class ConsumerTest {
	//consumer > accept 사용
	public static void main(String[] args) {
		Consumer<String> consumer = System.out::println;

		consumer.accept("ㅇ");

	}

}
