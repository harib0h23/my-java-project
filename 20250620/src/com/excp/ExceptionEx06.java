package com.excp;

public class ExceptionEx06 {
	// 메소드에 예외 선언하기
	public static void main(String[] args) throws Exception{   // 실행은 main이 갖고 있음. 밑으로 내려옴.
		method1();
		
	}
		static void method1() throws Exception{
			method2();
		}
		
		static void method2() throws Exception{
			throw new Exception();	
		}
		
		/*
		 *   1. 예외가 발생했을 때, 모두 3개의 메소드가 호출스택에 있으며  (스택 : 쌓음)
		 *   2. 예외가 발생한 곳은 제일 윗 줄에 있는 method2라는 것과
		 *   3. main method가 method1()을 그리고 method1()은 method2()를 호출했다
		 */
		
	
}
