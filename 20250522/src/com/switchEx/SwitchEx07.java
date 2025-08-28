package com.switchEx;

import java.util.*;

/*
 *  문]
 *      커피 메뉴의 가격을 알려주는 프로그램을 작성하시오.
 *      커피종류 : 에스프레소, 카푸치노, 카페라떼 -> 3500원
 *                  아메리카노 -> 2000원
 *                  그 외 -> 메뉴에 없습니다.
 *               로 출력.
 *               
 *      
 *      < 출력 결과 >
 *      무슨 커피 :  에스프레소
 *      에스프레소는 3500원입니다.
 *      
 */

public class SwitchEx07 {

	public static void main(String[] args) {

		
		Scanner sc= new Scanner(System.in);
		System.out.print("무슨 커피 : ");
		
		String coffee = sc.nextLine();		
		int price =0;
		
		switch(coffee) {
		case "에스프레소" : case "카페라떼" : case "카푸치노" :
			price = 3500;
			System.out.println(coffee+"는"+price+"원 입니다.");  //밑에 if로 묶을 수도 있음
		break;
		case "아메리카노" :
			price = 2000;
			System.out.println(coffee+"는"+price+"원 입니다.");  //밑에 if로 묶을 수도 있음
		break;													
		default : System.out.println("메뉴에 없습니다.");  		  //밑에 if로 묶을 수도 있음
		}
	
		
		//if(price != 0) {
		//	System.out.println(coffee+"는"+price+"원 입니다.");
		//}else
		//	System.out.println("메뉴에 없습니다.");

		
		
		/*		
		Scanner sc= new Scanner(System.in);
				
		System.out.print("무슨 커피 : ");
		String coffee = sc.nextLine();
		
		int c1 = 3500;
		int c2 = 2000;

		switch(coffee) {
		case "에스프레소" : 
			System.out.println("에스프레소는"+c1+"원 입니다.");
		break;
		case "카푸치노" : 
			System.out.println("카푸치노는"+c1+"원 입니다.");
		break;
		case "카페라떼" : 
			System.out.println("카페라떼는"+c1+"원 입니다.");
		break;	
		case "아메리카노" : 
			System.out.println("아메리카노는"+c2+"원 입니다.");
		break;		
		default :  //else와 비슷
		System.out.println("메뉴에 없습니다.");
		}*/
	}

}
