package lesson3;

public class PersonClass {
	private String name;
	private int age;

	 public PersonClass() {
		 name = "홍길동";
		 age = 20;

	 }

	 public PersonClass(String name, int age) {
		 this.name=name;
		 this.age=age;
	 }

	 public String getName() {
		 return name;
	 }

	 public void setName(String name) {
		 this.name = name;
	 }

	 public int getAge() {
		 return age;
	 }

	 public void setAge(int age) {
		 this.age = age;
	 }


}
