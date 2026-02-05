package lesson5;

import java.util.function.Function;

public class FuncTest {

	public static void main(String[] args) {
		//function > apply 사용
		//펑션: 하나의 인수 하나의 결과
		//미국여행: 1인당 10불짜리 식사 2명
		Function<Integer, Integer> multiby = x -> x * 2;
		System.out.println("총 식비:"+ multiby.apply(10));

		Function<Integer,Integer> add4 = x->x+4;

		Function<Integer,Integer> combine = multiby.andThen(add4);

		System.out.println("팁 포함:"+combine.apply(10));
	}

}
