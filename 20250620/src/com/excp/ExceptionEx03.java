package com.excp;

public class ExceptionEx03 {
	
	public static void main(String[] args) {

		System.out.println(1);
		System.out.println(2);
		try {
			System.out.println(3);
			System.out.println(0/0);  //예외가 발생
			System.out.println(4);     // 예외가 발생 후 건너뛰고 catch문으로 감
		} catch (ArithmeticException ae) {  // Exception하나로 다 처리 가능
			if(ae instanceof ArithmeticException) {
				System.out.println("true");
			}
			System.out.println(5);   // 예외가 발생하지 않으면 실행하지 않음.
		}catch(Exception e) {
			e.printStackTrace();   
				/*
				 *    printStackTrace();
				 *    예외 발생 당시의 호출 스택에 있었던 메소드의 정보와
				 *    예외 메세지를 화면에 출력한다
				 *    
				 *     getMessage();
				 *     발생한 예외클래스의 인스턴스에 저장된 메세지를 가져옴
				 */
			System.out.println(e.getMessage());
		}
		System.out.println(6);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
