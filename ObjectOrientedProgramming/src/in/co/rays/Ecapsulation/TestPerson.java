package in.co.rays.Ecapsulation;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class TestPerson {
	
	public static void main(String[]args) throws ParseException{
		
		Person P = new Person();
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    
    
     P.setName("pritam");
     P.setDob(sdf.parse("2007-02-06"));
     P.setAddress("indore");
     
     
     System.out.println(P.getName());
     
     
     System.out.println(P.getDob());
     
     
     System.out.println(P.getAddress());
     
     
     
     
		
		
		
	
		

	
		
	}

}
