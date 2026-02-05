package lesson6;

import java.time.LocalDate;
import java.util.Calendar;

public class CalendarTest {

	public static void main(String[] args) {
		Calendar cal = Calendar.getInstance();
		cal.set(2000,0, 1); //2000/01/01

		System.out.println(cal.get(Calendar.MONTH)+1);
		System.out.println(cal.get(Calendar.DATE));
		System.out.println("랜덤 날짜는 "+(int)((Math.random()*30)+1));

		LocalDate date2 = LocalDate.now();
		System.out.println(date2);

		LocalDate date3 = LocalDate.of(2020, 1, 1);
		System.out.println(date3);

	}

}
