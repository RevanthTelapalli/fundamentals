package com.codegnan.fundamentals;
import java.util.Scanner;
public class taxidriver2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		double kilometer=sc.nextDouble();
		double kilometers=kilometer<=2?50:kilometer>2 && kilometer<=10?50+(kilometer-2)*15: kilometer>10 && kilometer<20?170+(kilometer-10)*10:kilometer/5*100;
		System.out.println(kilometers);
		
		

	}

}
