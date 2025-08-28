package com.excp;

import javax.sound.midi.Track;

public class ExceptionEx02 {
	
	public static void main(String[] args) {
		int number = 100;
		int result = 0;
		
		for(int i = 0 ; i < 10 ; i++) {
			try {
			result =number /  (int)(Math.random()*10);
			System.out.println(result);	 // 에러를 발생할 가능성이 있는 코드
			}catch(ArithmeticException ae) {   // 그 에러를 처리하는 코드
				//ae.printStackTrace();
				System.out.println("0으로 나눌 수 없습니다.");
			}
			
		}

	
	
	}

}
