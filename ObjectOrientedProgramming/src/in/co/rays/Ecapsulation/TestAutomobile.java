package in.co.rays.Ecapsulation;

import java.text.ParseException;

public class TestAutomobile {
	
	public static void main(String[]args) throws ParseException{
		
		Automobile A = new Automobile();
		
		
		A.setcolor("black");
		
		A.setspeed(120);
		
		A.setmake("P");
		
		System.out.println(A.getcolor());
		
		System.out.println(A.getspeed());
		
		System.out.println(A.getmake());
		
		
	}
	}

