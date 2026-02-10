package lesson6;

import java.util.HashMap;
import java.util.Map;

public class MapTest {

	public static void main(String[] args) {
		Map<String,String> map = new HashMap<>();
		map.put("집", "출근");
		map.putIfAbsent("집", "퇴근");
		map.put("사과", "바나나");

		System.out.println(map.get("집");
		System.out.println(map.get("사과"));
	}

}
