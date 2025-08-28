package com.condition;

import java.io.IOException;

/*
 *  문] 
 *      사용자로부터 알파벳 한 문자를 입력받아
 *      소문자를 입력받았을 경우 대문자로 바꾸시고,
 *      대문자를 입력받았을 경우 소문자로 바꾸는 프로그램을 구현하시오.
 *      
 *      단, 입력은 System.in.read() 메소드로 처리하시오.
 * 
 */

public class IfEx12{

	public static void main(String[] args) throws IOException{

		// 변수 선언
		char ch;
		int n;
		
		//연산 및 처리작업		
		System.out.print("알파벳 입력 : ");
		 ch = (char)System.in.read();        // 문자로 받을 경우
		// n = System.in.read();                        // 정수형으로 받을 경우
		//System.out.println((char)(n-32));  //소문자에서 대문자로 바꿔줌
		
		 if (ch >= 'A' && ch <= 'Z' ) {        // 문자로 받을 경우
			 ch += 32;     //n값을 32 증가시켜라
			 System.out.println(ch);
			 
		 }else if(ch >= 'a' && ch <= 'z') {  // 입력값이 소문자라면,
			 ch -= 32;     //n값을 32 감소시켜라
			 System.out.println(ch);
		 }else {
			 System.out.println("입력 오류 입니다.");
			 return;
		 }
		 
		 /* 정수형으로 받을 경우
		//입력받은 값이 대문자라면,
		 if (n >= 65 && n <= 90) {
			 n += 32;     //n값을 32 증가시켜라
			 System.out.println((char)(n));
			 
		 }else if(n >=97 && n <=122) {  // 입력값이 소문자라면,
			 n -= 32;     //n값을 32 감소시켜라
			 System.out.println((char)(n));
		 }else {
			 System.out.println("입력 오류 입니다.");
			 return;
		 }
		*/
	}

}
