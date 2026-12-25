package in.co.rays.Ecapsulation;

import java.text.ParseException;

public class TestAccount {
	
	public static void main(String[]args) throws ParseException{
		
		Account A = new Account();
		
		
		
		A.setnumber("12345");
		
		A.setaccount("pritam");
		
		A.setbalance(10000);
		
		
		System.out.println(A.getnumber());
		
		System.out.println(A.getaccount());
		
		System.out.println(A.getbalance());
		
	}
	
}



