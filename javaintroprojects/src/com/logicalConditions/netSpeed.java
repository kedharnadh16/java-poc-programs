package com.logicalConditions;

import java.util.Scanner;

public class netSpeed {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		
		System.out.println(" eneter your InternetSpeed mbps");
		
		int netSpeed= sc.nextInt();
		
		
		if(netSpeed<0 ) {
			System.out.println(" invalid speed");
			
		}
		else if(netSpeed<=5) {
			System.out.println(" speed is low ");
			
		}else  if(netSpeed<=50) {
			System.out.println(" speed is average");
			
		}else if(netSpeed<=100) {
			System.out.println(" good");
			
		}else {
			System.out.println(" Excellent");
		}
		
	

	}

}
