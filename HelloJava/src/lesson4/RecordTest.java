package lesson4;

public class RecordTest {

	public static void main(String[] args) {
		var person = new Person("yj",33,"h4eagle");
		System.out.println(person.name());
		System.out.println(person.age());
		System.out.println(person.email());
	}

}
