package lesson6;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateTest {

	public static void main(String[] args) {
		Date date = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");
		SimpleDateFormat time = new SimpleDateFormat("hh:mm:ss");
		System.out.println(date.toString());
		System.out.println(sdf.format(date));

		System.out.println("현재 시각은 " +time.format(date));
	}

}
