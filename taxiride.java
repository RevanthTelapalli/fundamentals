package com.codegnan.fundamentals;
import java.util.Scanner;
public class taxiride {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int kilometer=sc.nextInt();
		int kilometers=kilometer<=2?(kilometer+25):kilometer>2 && kilometer>=8?(kilometer+15):kilometer>8 && kilometer<=20?(kilometer+10):(5/kilometer)*100;
		System.out.println(kilometers);
		
		

	}

}
