package in.co.rays.date;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class SimpleDateForamat {
	public static void main(String[]args) throws ParseException{
		Date d = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		System.out.println(sdf.format(d));
		
		System.out.println("-----------");
		
		
		
		String dob = "2007-02-06";
		
		System.out.println("String dob = + dob");
		
		Date date = sdf.parse(dob);
		
		System.out.println(date);
		
		
		
		
		
	}

}
