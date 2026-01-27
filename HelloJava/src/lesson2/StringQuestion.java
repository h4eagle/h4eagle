package lesson2;

import java.util.stream.;
public class StringQuestion {
   public static void main(String args[]) {​
      char a[] = {'C','o','m','p','u','t','e','r’} ;​
      String s1 = new String(a);​
      // 문자배열로부터 문자열객체 s1 생성​
      String s2 = new String(a,3,2);​
      // 문자배열로부터 부분 문자열을 추출하여 s2 생성​
      String s3 = new String("알기 쉽게 해설한 Java");​
      // 문자열로부터 직접 객체 s3 생성​
      System.out.println("문자열 s1 : " + s1);​
      System.out.println("문자열 s1의 길이 : " + s1.length());​
      System.out.println("문자열 s2 : " + s2);​
      System.out.println("문자열 s3 : " + s3);
      ​​
   }
}

​


