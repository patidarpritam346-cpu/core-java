package in.co.rays.basic;

import java.util.Scanner;

public class Testswitchscanner {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("entre your first digit");
		int a = sc.nextInt();
		System.out.println("entre your second digit");
		int b = sc.nextInt();
		System.out.println("select your operator +,-,*,/");
		String opr = sc.next();
		switch (opr) {
		case"+":
			System.out.println(a + b);
			break;
		case"-":
			System.out.println(a - b);
			break;
		case"*":
			System.out.println(a * b);
			break;
		case"/":
			System.out.println(a / b);
			break;
			
			
			
			
		
		}
		
		
		
		
		
	}

}
