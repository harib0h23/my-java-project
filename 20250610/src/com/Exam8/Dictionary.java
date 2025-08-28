package com.Exam8;

import java.util.Scanner;

public class Dictionary {
	
		
		private static String [] kor = {"사랑", "아기", "돈", "미래", "희망"};
		private static String[] eng = { "love", "baby", "money", "future", "hope" };

		public static String kor2Eng(String word) {
			// String str = null;
			for (int i = 0; i < kor.length; i++) {
				if (word.equals(kor[i])) {
					// str= eng[i];
					// return str; // 검색한 이름의 전화번호를 반환
					return eng[i];
				}
			}
			// return str;
			return null;
			// 검색코드 작성
		}

}
