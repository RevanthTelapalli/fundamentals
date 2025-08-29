package com.codegnan.fundamentals;
import java.util.Scanner;
public class leapyear {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter the year:");
		int year=scanner.nextInt();
		boolean result=(year%4==0)&&(year%100!=0||year%400==0);
		String results=result?"leapyear":"notleapyear";
		System.out.println(results);
		

	}

}
