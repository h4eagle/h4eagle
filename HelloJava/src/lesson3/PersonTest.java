package lesson3;

public class PersonTest {

	public static void main(String[] args) {
		PersonClass person = new PersonClass();
		person.setName("강호동");
	    person.setAge(20);

		System.out.println(person.getName());
		System.out.println(person.getAge());

	}

}
