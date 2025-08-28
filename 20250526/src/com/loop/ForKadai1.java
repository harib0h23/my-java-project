package com.loop;

public class ForKadai1 {

	public static void main(String[] args) {

		for(int n = 1 ; n <= 9 ; n++) {
			for(int dan = 2 ; dan <=4 ; dan++) {
				System.out.printf("%d*%d=%d", dan,n,dan*n);
				System.out.print("\t");
			}System.out.println();
		}
		
		System.out.println();
		
		for(int n = 1 ; n <= 9 ; n++) {
			for(int dan = 5 ; dan <=7 ; dan++) {
				System.out.printf("%d*%d=%d", dan,n,dan*n);
				System.out.print("\t");
			}System.out.println();
		}		
		
		System.out.println();
		
		for(int n = 1 ; n <= 9 ; n++) {
			for(int dan = 8 ; dan <=9 ; dan++) {
				System.out.printf("%d*%d=%d", dan,n,dan*n);
				System.out.print("\t");
			}System.out.println();
		}		
		
		System.out.println();		
		
	}
}
