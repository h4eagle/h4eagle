package lesson6;

import java.util.function.BiFunction;

public class BifuntionTest {
	//BiFunction > apply 사용
	public static void main(String[] args) {
		BiFunction<String,String,String> append = String::concat;


		System.out.println(append.apply("하",".."));


	}

}
