package com.loop;

//과제 풀이

import java.util.*;
public class ForKadai1__ {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("단 입력 : ");
		int n = sc.nextInt();
		int i, j, k;
		for(i=1 ; i<9 ; i+=n){			
			for(j=1; j<=9 ; j++) {								
				for(k=1 ; k<=n ; k++) {
					if(i+k <= 9) //입력하는 단의 범위는 9단까지
					System.out.printf("%d * %d = %d\t\t", i+k, j, ((i+k)*j));				
				}System.out.println();
			}		
			System.out.println();
		}
		
	}

}
