package com.codegnan.fundamentals;
import java.util.Scanner;
public class discountcalculator {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter the marks:");
		double marks=scanner.nextDouble();
		String mark=(marks>=90)?"ograde":(marks>=80)?"sgrade":(marks>=70)?"agrade":(marks>=60)?"bgrade":(marks>=50)?"cgrade":(marks>=40)?"dgrade":"fgrade";
		System.out.println(mark);
		
		
		

	}

}
