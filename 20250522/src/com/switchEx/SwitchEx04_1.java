package com.switchEx;

import java.util.Scanner;

public class SwitchEx04_1 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("주민등록번호 입력 (123456-1234567) : ");
		String jumin = sc.nextLine();
		
		char gender = jumin.charAt(7);
		System.out.println(gender);
		
	}

}
