package com.variable;

/*
 * 		논리연산자(boolean) : &&(and), ||(or), !(not) 
 */

public class OperEx04 {

	public static void main(String[] args) {
		
		boolean a;
		boolean b;
		
																// a = true, b = false  ... true
		if((a = 4 > 3) || (b = 5 > 7)) { //여기를 조작해서 에러를 없애는 법 ... ||를 |로 수정
			System.out.println("a :"+a);
			System.out.println("b :"+b);
			
			//에러 원인 : 초기화 되지 않음  =false 를 붙어야 함 / 초기화 하지 않고 에러를 없애는 법..?
			
			
			
		}
			
	}

}
