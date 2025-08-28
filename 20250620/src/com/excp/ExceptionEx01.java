package com.excp;

/*
 *   예외 처리
 *   정의 : 프로그램 실행시 발생할 수 있는 예외에 대비한 코드를 작성하는 것.
 *   목적 : 프로그램의 비정상 종료를 막고, 정상적인 실행상태를 유지하는 것.
 *   
 *   예외를 처리하기 위한 try ~ catch 문
 *   
 *   try{
 *      // 예외가 발생할 가능성이 있는 코드를 작성
 *   }catch(Exception e1){
 *   	//Exception e1이 발생했을 경우 이를 처리하기 위한 코드를 작성
 *   }catch(Exception e2){
 *     //Exception e2이 발생했을 경우 이를 처리하기 위한 코드를 작성
 *   }catch(Exception e3){
 *     //Exception e3이 발생했을 경우 이를 처리하기 위한 코드를 작성
 *   }                     ... 다중catch문
 */

public class ExceptionEx01 {
	
	public static void main(String[] args) {
		
		try {
			try {} catch (Exception e) {}
		} catch (Exception e) {
			try {} catch (Exception e1) {}   // 변수 e가 중복선언되면 안된다.
 		}
		
		try {        // 다른 블록은 상관없음
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
