package com.codegnan.fundamentals;
import java.util.Scanner;
public class incometax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		double tax_amount=sc.nextDouble();
		double final_amount=(tax_amount<300000)?0.05*tax_amount:tax_amount<=1000000?tax_amount*0.10:tax_amount/0.15;
		final_amount=(tax_amount>2000000)?final_amount*0.99:final_amount;
		System.out.println(final_amount);
		sc.close();
	
		
		

	}

}
