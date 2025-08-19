package com.dev;

import java.util.Scanner;

public class MyFirstExample {
	
	public static void main(String[] args) {
		int x,y,sum;
		Scanner obj = new Scanner (System.in); 
		System.out.println("Enter your x value");
		x=obj.nextInt();
		System.out.println("Enter yout y Value");
		y=obj.nextInt();
		sum = x+y;
		System.out.println("Sum---->" + sum);
		
		float a,b,sub;
		Scanner objj = new Scanner (System.in); 
		System.out.println("Enter your a value");
		a=objj.nextFloat();
		System.out.println("Enter yout b Value");
		b=objj.nextFloat();
		sub = a+b;
		System.out.println("float--->" + sub);
		
		double c,d,mul;
		Scanner ob = new Scanner (System.in); 
		System.out.println("Enter your c value");
		c=ob.nextDouble();
		System.out.println("Enter yout d Value");
		d=ob.nextDouble();
		mul= c*d;
		System.out.println("double--->" + mul);
		
		System.out.println("enter the first String(str1)");
		String str1=obj.nextLine();
		System.out.println();
		System.out.println("enter the second String (str2)");
		String str2=obj.nextLine();
		
		String str3 = str1+str2;
		System.out.println("the concatenate string is "+str3);
		obj.close(); // Scanner ends
		
		
		
		
		
	}
	
}
