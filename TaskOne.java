package com.dev;
import java.util.Scanner;

public class TaskOne {
		public static void main (String[]args) {
			Scanner strobj = new Scanner(System.in);
			System.out.println("Enter your numeric value");
			String numval = strobj.nextLine();
			 
			int integerValue = Integer.parseInt(numval);
			long longValue = Long.parseLong(numval);
			float floatValue= Float.parseFloat(numval);
			double doublevalue = Double.parseDouble(numval);
			
			System.out.println("converted to int "+ integerValue);
			System.out.println("converted to long "+longValue);
			System.out.println("converted to float "+floatValue);
			System.out.println("converted to double "+doublevalue);
			
		}
}
