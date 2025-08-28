package com.loop;

/*
 *  문]
 *      다음과 같이 중첩 for문을 이용하여 구현하시오.
 *      
ABCDEFGHIJKLMNOPQRSTUVWXY
  BCDEFGHIJKLMNOPQRSTUVWX
    CDEFGHIJKLMNOPQRSTUVW
      DEFGHIJKLMNOPQRSTUV
        EFGHIJKLMNOPQRSTU
          FGHIJKLMNOPQRST
            GHIJKLMNOPQRS
              HIJKLMNOPQR
                IJKLMNOPQ
                  JKLMNOP
                    KLMNO
                      LMN
                        M
 *          
 *      
 */

public class ForEx09 {

	public static void main(String[] args) {
		
		for(char a='A'; a <= 'Z'; a++) {    //A(65)부터 Z(90)까지 
			for(int c=0; c<a-65; c++) {     //0(65-65)부터 25(90-65)까지 출력값을 하나씩 늘려감
				System.out.print("  ");
			}
			for(int b=a ; b<='Z'-(a-65); b++) {  //a값이 (1씩)늘어나는 만큼 Z에 값을 빼줌(			
				System.out.print((char)b);
			}
			System.out.println();
		}
		
		
		
		/* ㅠㅠ
		for(char i = 1 ; i<=13;i++) {
			for(char a = 0 ; a <= i ; a++) {				
				System.out.print("  ");
			}
			for(char b = 'A' ; b <= 'Z'; b++) {
				
				System.out.print(b);				
			}System.out.println();
		}
		*/
		
	}

}
