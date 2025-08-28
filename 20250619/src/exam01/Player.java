package exam01;

import java.util.*;
public class Player {

	private String name; //참가자 이름
	private String word;  //참가자가 입력한 단어
	private Scanner sc;
	
	public Player(String name) {   //참가자 이름 입력
		this.name = name;
		sc = new Scanner(System.in);
	}
	
	public String getName() {
		return name;
	}


// 참가자의 이름과 그의 단어를 입력받는다.
	public String getWordFromUser() {   
		System.out.println(name+" : ");
		word = sc.next();
		return word;
	}
	
	//단어 끗말잇기 일치 확인, 성공하면 true 리턴
/*	public boolean checkSuccess() {
		int lastIndex = word.length() - 1;                    //마지막 문자에 대한 인덱스		
		char lastChar = word.charAt(lastIndex);         // 마지막 문자
		char firstChar = word.charAt(0);                     // 첫번째 문자
		
		if(lastChar == firstChar) {
			return true;
		}else {
			return false;
		}*/
	
	
	public boolean checkSuccess(String w1, String w2) {
		
		char LastChar = w1.charAt(w1.length() - 1);         // 마지막 문자
		char firstChar = w2.charAt(0);   		
		if(LastChar == firstChar) {
			return true;
		}else {
			return false;
		}
		
		
	}
	
}
