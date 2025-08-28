package com.switchEx;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/*
 * 문]
 *      사용자로부터 두 정수와 연산자를 받아 해당 연산을 처리하는 프로그램을 구현하시오.
 *      
 *      출력결과
 *      첫번째 정수입력 :
 *      연산자 입력 (+ - * / ) : 
 *      두번째 정수 입력 :
 *      
 *      
 *      
 */
public class SwitchEx02 {

	public static void main(String[] args) throws NumberFormatException, IOException {
		
		BufferedReader br = 
				new BufferedReader(new InputStreamReader(System.in));
		
		//Scanner sc = new Scanner(System.in);
		
		int n1, n2; // 임의의 정수를 저장할 변수
		char ch; //연산자를 저장할 변수
		
		System.out.print("첫번째 정수입력 : ");
		//n1 =sc.nextInt();
		n1 = Integer.parseInt(br.readLine());
		
		System.out.print("연산자 입력(+, -, *, /) :");
		//ch = sc.next().charAt(0);
		ch = br.readLine().charAt(0); 
		
		/*ch = (char)System.in.read();
		System.in.skip(2);
		*/
		
		/* System.in.read();
		 * System.in.read();
		*/
		
		System.out.print("두번째 정수입력: ");
		//n2 =sc.nextInt();
		n2 = Integer.parseInt(br.readLine());
		
		switch (ch) {
		case '+' : System.out.printf("%d + %d = %d",n1, n2, n1+n2);
		break;
 		case '-' : System.out.printf("%d - %d = %d",n1, n2, n1-n2);
		break;
		case '*' : System.out.printf("%d * %d = %d",n1, n2, n1*n2);
		break;
		case '/' : System.out.printf("%d / %d = %d",n1, n2, n1/n2);
		break;
		
		}
		
		
		
	}

}
