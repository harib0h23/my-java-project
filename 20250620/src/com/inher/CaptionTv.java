package com.inher;

public class CaptionTv extends Tv{
	
	boolean caption; // 캡션 상태(on/off)
	
	void displayCaption(String text) {
		if(caption) {   // 캡션상태가 on(true)이라면
			System.out.println(text);   // text를 출력해준다.
		}
	}

}
