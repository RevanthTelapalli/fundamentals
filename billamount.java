package com.codegnan.fundamentals;
import java.util.Scanner;
public class billamount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter the bill amount:");
		int amount=scanner.nextInt();
		int result= amount>=1000;
	    int results=(result/10)*100;
		

	}

}
