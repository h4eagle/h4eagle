package lesson3;

public class StringTest2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String poem = "나보기가역겨워"+"가실때에는";
	    System.out.println(poem);

	    String poem2 = """
	    		나보기가역겨워
	    		가실때에는
	    		""";
	    System.out.println(poem2);


	   String wedding =MessageFormat.format("""

	   		<신부:> {0}
	   		<신랑>
	   		 {1}

	   		""");


	   System.out.println(wedding);






	}

}
