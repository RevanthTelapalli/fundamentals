package com.codegnan.fundamentals;
import java.util.Scanner;
public class gratestnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter the first number:");
		int First=scanner.nextInt();
		System.out.println("enter the second number:");
		int second=scanner.nextInt();
		String result=First<second?"2nd is greatest":"1st is greatest";
		System.out.println(result);

	}

}
