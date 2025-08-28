package com.example;

/*
 *   문]
 *       정수로 된 돈의 금액을 입력받아 
 *       오만원권, 만원권, 천원권, 500원 동정, 100원 동전, 50원 동전, 10원 동전, 1원 동전이
 *       각각 몇 개인지를 변환하는 프로그램을 구현하시오.
 *       단, if문만 사용하세요. 
 *       
 *       < 출력 결과 >
 *       금액 입력 : 65376
 *       오만원권 1매
 *       만원권 1매
 *       천원권 5매
 *       (오백원 0개)
 *       백원 3개 
 *       오십원 1개
 *       십원 2개
 *       일원 6개
 */

import java.util.*;

public class Exem03 {

	public static void main(String[] args) {
		
		// 돈의 종류 상수화
		final int oman = 50000;
		final int man = 10000;
		final int ochun = 5000;
		final int chun = 1000;
		final int obaek = 500;
		final int baek = 100;
		final int osip = 50;
		final int sip = 10;
		final int il = 1;                 //상수화 하지 않고 if문에서 숫자로 입력 가능

		Scanner sc = new Scanner(System.in);
		System.out.print("금액 입력 : ");
		int don = sc.nextInt();
		int a = 0, b = 0, c = 0, d = 0, e = 0, f = 0, g = 0, h = 0, i = 0;

		if (don != 0) {                     //(don > 0) 도 가능
			a = don / oman;  //오만원권 갯수 구하기
			 don %= oman;    //오만원권을 뺀 나머지 값 내기
			System.out.println("오만원권" + a + "매");
		}
		if (don != 0) {
			b = don / man;   //만원권 갯수 구하기
			 don %= man;     //만원권을 뺀 나머지 값 내기
			System.out.println("만원권" + b + "매");
		}
		if(don != 0) {
			 c = don/ochun;   //오천원권 갯수 구하기
			 don %= ochun;    //오천원권을 뺀 나머지 값 내기
			System.out.println("오천원권"+c+"매");
		}
		if(don != 0) {
			 d = don/chun;     // ...
			 don %= chun;
			System.out.println("천원권"+d+"매");
		}
		if(don != 0) {
			 e = don/obaek;
			 don %= obaek;
			System.out.println("오백원"+e+"개");
		}		
		if(don != 0) {
			 f = don/baek;
			 don %= baek;
			System.out.println("백원"+f+"개");
		}
		if(don != 0) {
			 g = don/osip;
			 don %= osip;
			System.out.println("오십원"+g+"개");
		}		
		if(don != 0) {
			 h = don/sip;
			 don %= sip;
			System.out.println("십원"+h+"개");
		}	
		if(don != 0) {
			 i = don/il;
			 don %= il;
			System.out.println("일원"+i+"개");
		}
	}
}
