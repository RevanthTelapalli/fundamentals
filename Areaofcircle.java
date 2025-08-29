package com.codegnan.fundamentals;

import java.util.Scanner;

public class Areaofcircle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Scanner scanner=new Scanner(System.in);
		  System.out.println("enter the raduis:");
         int radius=scanner.nextInt();
         double area=3.14*radius*radius;
         System.out.println(area);
         scanner.close();
  
	}

}
