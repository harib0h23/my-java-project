package com.loop;

public class ForEx06 {

	public static void main(String[] args) {

		for(char ch='A'; ch<='Z' ; ch++) {
			System.out.print(ch+" ");
		}
		System.out.println();
		for(int ch=65; ch<=90 ; ch++) {
			System.out.print((char)ch+"  ");  //정수형태(int)를 문자(char)로 바꿔줌
		}		
		System.out.println();
		System.out.println();
		
		
		//이중for문으로 줄여가보기
		for(char ch='A' ; ch <='Z' ; ch++) {
			for(char bb=ch; bb <= 'Z' ; bb++) {
				System.out.print(bb);
			}
			System.out.println();
		}		
		
	}

}
