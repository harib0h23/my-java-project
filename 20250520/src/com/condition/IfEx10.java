package com.condition;

import java.util.*;

/*
 *  문]
 *  	사용자로부터 알파벳 한 문자를 입력받아 
 *  	입력받은 알파벳이 모음일 경우만 출력하는 프로그램을 구현하시오.
 *  
 *      단, 대 소문자 모두를 적용하도록 한다. 
 *      또한, 알파벳 이외의 문자가 입력 되면 입력오류를 출력한다.
 *      
 *      문자 입력 : a 
 *      모음
 *     
 *      문자 입력 : b
 *      
 *      문자 입력 : 1 
 *      입력오류 
 */

public class IfEx10 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		char ch;
		
		System.out.print("알파벳 입력 : ");
		ch = sc.next().charAt(0); 
		
		if ((ch >= 'a' && ch <= 122 ) || (ch >= 'A' && ch <= 90)) {   // '문자(알파벳)' 혹은 아스키코드
			if (ch == 'a' || ch == 'i' || ch == 'u' || ch == 'e'|| ch == 'o'|| ch == 'A'|| ch == 'I'|| ch == 'U'|| ch == 'E'|| ch == 'O') 
				System.out.print("모음");
			else 										
				System.out.print("자음");  //  return ; 만 써도 됨
		}
		else
			System.out.print("입력오류");		
				
				
	}

}
