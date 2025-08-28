package com.switchEx;

/*
 *  문]
 *     주민등록번호 7번째 자리를 입력받아 년도와 성별을 출력하는 프로그램을 구현하시오.
 *     switch ~ case 문 활용
 *		
 *		7번째 자리
 *     1 2 -> 1900
 *     3 4 ->  2000
 */

import java.util.Scanner;

public class SwitchEx06 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("주민등록번호 입력 (123456-1234567) : ");
		String jumin = sc.nextLine();
		
		char gender = jumin.charAt(7);
		
		switch (gender) {
		case '1' : case '3' : // 남성
			switch (gender) {
			case '1' : System.out.println("1900년대생 남성");
			break;
			case '3' : System.out.println("2000년대생 남성");
			break;
			}
		break;
		case '2' : case '4' : // 여성
			switch (gender) {
			case '2' : System.out.println("1900년대생 남성");
			break;
			case '4' : System.out.println("2000년대생 남성");
			break;
			}
		break;
		}
		
		//switch ~ case 중첩은 잘 안씀
		
	}

}
