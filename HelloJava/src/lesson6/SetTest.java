package lesson6;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class SetTest {

	public static void main(String[] args) {

		List<String> list = new ArrayList<String>();


		list.add("apple");
		list.add("banana");

		Set<String> clear = new LinkedHashSet<>(list);
		clear.add("apple");
		clear.add("choco");

		System.out.println(clear);

		Iterator<String> it = clear.iterator();
		while(it.hasNext()) {
			String str = (String)it.next();
			System.out.println(str);
		}
	}

}
