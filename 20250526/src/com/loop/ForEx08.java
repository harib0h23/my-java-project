package com.loop;

/*
 *  문]
 *      다음과 같이 중첩 for문을 이용하여 구현하시오.
 *      
 *                       0
 *                     101
 *                   21012
 *                 3210123
 *                432101234
 *              54321012345
 *            6543210123456
 *          765432101234567
 *          
 *      Math.abs(i)
 */

public class ForEx08 {

	public static void main(String[] args) {
		
		final int num=7; //final : 변하지 않는 상수로 만들어줌		
		for(int a = 0 ; a <=7 ; a++) {
			
			for(int b = num ; b>=-num ; b--) {
				
				if(Math.abs(b)>a)
					System.out.print("  ");
				else
					System.out.print(Math.abs(b));
			}
			System.out.println();
		}		
		
	}

}
