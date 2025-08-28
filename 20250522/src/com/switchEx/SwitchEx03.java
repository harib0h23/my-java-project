package com.switchEx;

import java.util.Scanner;

/*
 *  문]
 *      월을 입력받아 월에 해당하는 계절을 출력하는 프로그램을 구현하시오.
 *      단, switch ~ case 문 활용
 */

public class SwitchEx03 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int m;
		System.out.print("월 입력 : ");
		m = sc.nextInt();
		
		
		switch (m) {
		case 3 : case 4 : case 5 :
			System.out.println("봄입니다.");
		break;
		case 6 : case 7 : case 8 : 
			System.out.println("여름입니다.");
		break;
		case 9 : case 10 : case 11 :
			System.out.println("가을입니다.");
		break;
		case 12 : case 1 : case 2:
			System.out.println("겨울입니다.");
		break;
		default :
			System.out.println("입력 오류");
		
		}
		
		/*
		m = sc.nextInt()/3;		
		switch (m) {
		case 1 :
			System.out.println("봄입니다.");
			break;
		case 2 :
			System.out.println("여름입니다.");
			break;
		case 3 :
			System.out.println("가을입니다.");
			break;
		default :
			System.out.println("겨울입니다.");
		}
		*/
		
	}

}
