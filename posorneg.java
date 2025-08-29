package com.codegnan.fundamentals;
import java.util.Scanner;
public class posorneg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number:");
		int num=sc.nextInt();
		String result=num>=0?"positive":"negative";
		System.out.println(result);

	}

}
