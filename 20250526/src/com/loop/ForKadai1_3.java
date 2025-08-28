package com.loop;

import java.util.*;
public class ForKadai1_3 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("숫자 입력 : ");
		int n = sc.nextInt();

		for (int a = 2; a <= 8; a += n) {
			for (int b = 1; b <= 9; b++) {
				for (int c = a; c <= a + n - 1; c++) {
					if (c < 10) {
						System.out.printf("%d*%d=%d", c, b, c * b);
						System.out.print("\t");
					}
				}
				System.out.println();
			}
			System.out.println();
		}

	}

}
