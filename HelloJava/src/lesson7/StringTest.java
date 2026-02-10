package lesson7;


import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StringTest {

	public static void main(String[] args) {
		List<String> movies = Arrays.asList("서울의 봄","남산의 부장들","돈ㄷ","공동경비구역","하얼빈");
		Stream<String> stream1 = movies.stream();
		/*Stream<String> stream2 = stream1.	filter(name -> name.length()>3)
		.map(n -> n+"봄")
		.sorted();
		List<String> result = stream2.collect(Collectors.toList());

		for(String m :result) {
			System.out.println(m);
		}*/
		//.map();
		Optional<String> first = stream1.filter(name -> name.startsWith("서울")).findFirst();
		/*if(!first.isEmpty()) {
			System.out.println(first.get());
		}
		else {
			System.out.println("ㄴㄴ	");
		}*/
		System.out.println(first.orElse("그런 영화 없음"));

		Stream<String> stream3 = movies.stream();

		boolean allMatch = stream3.allMatch(name ->name.length()>1);
		System.out.println("1자 이하 영화 없음? : "+ allMatch);



	}

}
