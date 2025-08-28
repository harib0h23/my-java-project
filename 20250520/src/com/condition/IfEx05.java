package com.condition;

import java.io.*;
import java.util.Scanner;

/*
 *  문]
 *      사용자로부터 임의의 정수를 입력받아 
 *      입력받은 정수가 2의 배수인지, 3의 배수인지, 2와 3의 배수인지, 2와 3의 배수가 아닌지를
 *      판정하는 프로그램을 구현하시오      
 *        if문 활용
 */

public class IfEx05 {

	public static void main(String[] args) throws IOException{

		Scanner sc = new Scanner(System.in);

		int n;
		//String str;
		
		
		System.out.print("정수 입력 : ");
		n = sc.nextInt();
	
		if (n % 2 == 0 && n % 3 == 0) {
			System.out.println(n+"2와 3의 배수입니다.");
		}else if (n % 2 == 0) {
			System.out.println(n+"2의 배수입니다.");
		}else if (n % 3 == 0) {
			System.out.println(n+"3의 배수입니다.");
		}else {
			System.out.println(n+"2와 3의 배수가 아닙니다.");
		}
		
		
		
		
		
		
		
		
		
		
		/*
		System.out.print("정수 입력 :");
		if (n % 2 == 0) { 			
			if (n % 3 == 0)
				System.out.println(str+"==>2와 3의 배수");
			else 
				System.out.println(str+"==>2의 배수");
		}
		else
			
		*/
		
		
	}

}
