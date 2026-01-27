package lesson2;
import java.util.Scanner;
public class ArrayTest {

	public static void main(String[] args) {
		int[] array = new int[5];
		int[] numbers = {1,3,5,7,9};
		int i;

		/*Scanner scan = new Scanner(System.in);
		for(i=0;i<5;i++) {
			System.out.print("배열에 넣을 "+ (i+1)+"번째 수를 입력하세요: ");
			array[i]=scan.nextInt();
		}

		System.out.println("배열에 넣어진 수는 다음과 같습니다.");

		for(i=0;i<5;i++) {
			System.out.print(array[i]+" ");
		}

		for(i=0;i<numbers.length;i++) {
			System.out.println(numbers[i]);
		}*/

		/*for(int num : numbers) {
			System.out.println(num);
		}*/

		/*int[][] matrix = {
				{10, 20, 30},
				{40, 50, 60},
				{70, 80, 90}
		};

		int k;
		int t=1;
		for(i=0;i<matrix.length;i++) {
			for(k=0;k<matrix[i].length;k++) {
				System.out.println(matrix[i][k]);
			}
		}*/

		//System.out.println(matrix[1][1]);

		String title = "아바타";
		System.out.println(title.charAt(2));
		System.out.println(title.length());
	}

}
