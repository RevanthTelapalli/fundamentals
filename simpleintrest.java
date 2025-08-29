package com.codegnan.fundamentals;
import java.util.Scanner;
public class simpleintrest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc= new Scanner(System.in);
System.out.println("enter the principle:");
double principle=sc.nextDouble();
System.out.println("enter the Time:");
double time=sc.nextDouble();
System.out.println("enter the Rate:");
double rate=sc.nextDouble();
double PTR=(principle*time*rate)/100;
System.out.println(PTR);


	}

}
