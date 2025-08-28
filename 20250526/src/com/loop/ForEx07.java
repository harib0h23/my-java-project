package com.loop;

/*
 *  문]
 *  	 알바벳 한 문자를 입력받아
 *      입력받은 문자부터 A까지 감소시키며 출력하는 프로그램을 구현하시오.
 */
import java.util.*;
public class ForEx07 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("알파벳 입력 : ");
		char al = sc.next().charAt(0);
		
		if(al >= 'a' && al <='z') {       // 소문자 영역 설정
			for(char pha = al ; pha >= 'a' ; pha--) {            //변수 char
				System.out.print(pha);
			}
		}else if(al >= 'A' && al <='Z') {     // 대문자 영역 설정
			for(int pha = al ; pha >='A' ; pha--) {
				System.out.print((char)pha);                        //변수 int로 쓸 경우 (char) 붙이기
			}
		}else {
			System.out.println("입력 오류");
		}			
		
		
	}

}
