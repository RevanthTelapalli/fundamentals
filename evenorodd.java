package com.codegnan.fundamentals;
import java.util.Scanner;
public class evenorodd {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		
		System.out.println("enter the number:");
		int num=scanner.nextInt();
		String number=num%2==0?"even":"odd";
		System.out.println(number);

	}

}
