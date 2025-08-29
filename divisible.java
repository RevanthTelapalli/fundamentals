package com.codegnan.fundamentals;
import java.util.Scanner;
import java.util.Scanner;
public class divisible {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter the number:");
		int num=scanner.nextInt();
		String result=num%3==0 && num%5==0?"divisible":"notdivisible";
		System.out.println(result);
	}

}
