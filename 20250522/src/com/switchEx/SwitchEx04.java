package com.switchEx;

import java.io.IOException;
import java.util.Scanner;

/*
 *  문]
 *     주민등록번호 7번째 자리를 입력받아 년도와 성별을 출력하는 프로그램을 구현하시오.
 *     switch ~ case 문 활용
 *		
 *		7번째 자리
 *		9 0 -> 1800
 *     1 2 -> 1900
 *     3 4 ->  2000
 */

public class SwitchEx04 {

	public static void main(String[] args) throws IOException {

		System.out.print("주민등록번호 7번째 자리 : ");
		int x = System.in.read()-48;
		
		int year = 0;
		String gender = " ";
		switch (x) {
		case 9 : case 0 :
			year = 1800;
			break;
		case 1 : case 2 :
			year = 1900;		
			break;
		case 3 : case 4 :
			year = 2000;
			break;
		default :
			System.out.println("입력 오류");
			System.exit(-1);  //return; 과 똑같음. 더이상 진행하지 않음.
		}
		
		gender = (x % 2 == 0) ? "여성" : "남성";
		System.out.println("당신은 "+year+"년대생"+gender+"입니다.");
				
				
		/*
		Scanner sc = new Scanner(System.in);
		System.out.print("주민등록번호 7번째 자리 : ");
		int n = sc.nextInt();
		
		switch (n) {
		case 9 : 
			System.out.println("1800년대생 남자입니다.");
			break;
		case 0 :
			System.out.println("1800년대생 여자입니다.");
			break;
		case 1 :
			System.out.println("1900년대생 남자입니다.");
			break;
		case 2 :
			System.out.println("1900년대생 여자입니다.");
			break;
		case 3 :
			System.out.println("2000년대생 남자입니다.");
			break;
		case 4 :
			System.out.println("2000년대생 여자입니다.");
			break;
		default :
			System.out.println("입력 오류입니다.");	
		
		
		}
		*/

	}

}
