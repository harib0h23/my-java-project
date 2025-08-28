package com.condition;

import java.io.IOException;
import java.util.Scanner;

/*
 *  문]
 *      사용자로부터 임의의 정수를 입력받아 
 *      입력받은 정수가 양수인지, 음수인지 0인지를 판정하는 프로그램을 구현하시오
 *      (중첩 if문 사용)
 *      
 *      단, Scanner 클래스로 
 *      또한 조건 삼항연산자도 구현하시오
 *      
 */

public class IfEx03 {

	public static void main(String[] args) throws IOException {

		Scanner sc = new Scanner(System.in);
		int n;
		String str;
		
		System.out.print("정수 입력 :");
		n =sc.nextInt();
		
		/* (1)중첩if문
		if (n >= 0) {
			if(n == 0) {
				str = "0";
			}else {
				str = "양수";
			}
		}else 
			str=  "음수";
		
		System.out.println(n+"==>"+str);
		 */
		
		// (2) 삼항연산자
		//str = (n<0) ? "음수" : ((n==0) ? "0" : "양수");
		//System.out.println(n+"==>"+str);
		
		// (3) if문
		if(n == 0)
			str = "0";
		else if (n < 0)
			str = "음수";
		else
		    str = "양수";
		System.out.println(n+"==>"+str);
		
		
		/* 내 답안
		str =((n>0) ? "양수" : "음수");

		
		if (n == 0)
			str = "0";
			
		System.out.println(str);

		*/
		
		
		
		
	}

}
