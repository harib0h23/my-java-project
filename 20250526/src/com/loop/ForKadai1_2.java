package com.loop;

public class ForKadai1_2 {

	public static void main(String[] args) {
		
		for(int a = 2 ; a <=8 ; a+=3) {
		for(int n = 1 ; n <= 9 ; n++) {
			for(int dan = a ; dan <=a+2 ; dan++) {
				if(dan<10) {
				System.out.printf("%d*%d=%d", dan,n,dan*n);
				System.out.print("\t");		
				}		
			}System.out.println();
		}System.out.println();
		}
		
	}

}
