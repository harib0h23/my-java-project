package com.Exam8;

import java.util.Scanner;

public class DicApp {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Dictionary dic = new Dictionary();
		String word;
		System.out.println("한영 단어 검색 프로그램입니다.");

		while (true) {
			System.out.print("한글 단어 : ");
			word = sc.next();
			if (word.equals("그만")) {
				System.out.println("프로그램을 종료합니다.");
				break;
			}
			
			String eng = dic.kor2Eng(word);
			if (dic.kor2Eng(word) == null) {
				System.out.println(word + "는 저희 사전에 없습니다.");
			} else {
				System.out.println(word + "는 " + eng + "입니다");
			} 
			
			/*
			 * String eng = dic.kor2Eng(word); if(eng == null) { System.out.println(word +
			 * "는 저희 사전에 없습니다."); }else { System.out.println(word+ "는 " + eng + "입니다");
			 * 
			 * }
			 */

		}
	}

}
