package lesson3;

public class StringTest {

	public static void main(String[] args) {
		int val;
		// TODO Auto-generated method stub
		String name1 = "강호동";
		String name2 = "황정민";

		/*if(name1.equals(name2)) {
			System.out.println("이름 같음");
		}
		else {
			System.out.println("다름");
		}

		val=name1.compareTo(name2);


		if(val==0) {
		System.out.println("같음");
		}
		else if(val<0) {
			System.out.println(name1 + "이 작네요");
		}
		else {
			System.out.println(name1 + "이 크네요");
		}*/

		String s = name1.substring(1, 3);
		String s2 = name1.substring(1);
		System.out.println(s);
		System.out.println(s2);
		String s3 = "120322-4920981";
		System.out.println(s3.charAt(7));

		if(s3.charAt(7)=='4') {
			System.out.println("female");
		}
		else {
			System.out.println("male");
		}

		String num = String.valueOf(1000);

		System.out.println(num);
		
	}


}
