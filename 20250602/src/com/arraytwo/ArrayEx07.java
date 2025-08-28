package com.arraytwo;

/*
 *  문]
 *    영 단어를 보여주고 단어의 뜻을 알아맞추는 프로그램을 구현하시오.
 *    
 *    chair의 뜻은? 바꾸다.
 *    틀렸습니다. 정답은 의자입니다.
 *    
 *     computer 의 뜻은? 컴퓨터
 *     정답입니다.
 * 
 */

import java.util.*;
public class ArrayEx07 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		String[][] words = {
				{ "chair", "의자" }, { "computer", "컴퓨터" }, { "integer", "정수" }, { "love", "사랑" }, { "happy", "행복" }, };
		for (int i = 0; i < words.length; i++) {
			System.out.printf("문%d] %s의 뜻은?", i + 1, words[i][0]);   //질문
			String str = sc.nextLine();          //대답 받기
			//입력받은 값과 배열의 열의 값과 비교
			if(str.equals(words[i][1])){
				System.out.println("정답입니다.");
			}else {
				System.out.println("틀렸습니다. 정답은"+words[i][1]+"입니다.");
			}
		}

	}

}
