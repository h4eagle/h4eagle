package lesson2;

public class While2 {

	public static void main(String[] args) {
		int i=0;
		int k;       
		int t=0;

		while(i<5) {
			System.out.println("Skip");
			i++;
		}

		for(k=0;k<4;k++) {
			System.out.println("next");
		}

		do{
			System.out.println("a");
			t++;
		}while(t<2);

	}

}
