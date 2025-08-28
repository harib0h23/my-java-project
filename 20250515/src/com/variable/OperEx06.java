package com.variable;

public class OperEx06 {

	/*
	 * 복합대입연산자(복합연산자,배정연산자) : +=, -=, ... 을 말함
	 * a = a + b ... a += b
	 */
	
	public static void main(String[] args) {
		
		int a = 10;
		int result = 0;
		
		result += a;  //... result = result + a 
		System.out.println("result :"+result); //값은 10
		result *= a;
		System.out.println("result :"+result); // 위에 result값(=10)에서 계산되므로 100이 됨
		result -= a;
		System.out.println("result :"+result); // 위에 result값(=100)에서 계산되므로 90이 됨
		result /= a;
		System.out.println("result :"+result); // 90/10=9
		result %= a;
		System.out.println("result :"+result); // 9%10=9
		
	}

}
