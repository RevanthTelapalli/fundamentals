package com.codegnan.fundamentals;
import java.util.Scanner;
public class passorfail {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter the marks:");
		int pf=scanner.nextInt();
		
		String result= pf<=30?"fail":"pass";
		System.out.println(result);
		

	}

}
