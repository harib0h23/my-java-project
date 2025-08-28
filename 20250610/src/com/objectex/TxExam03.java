package com.objectex;

/*
 *  객체 배열
 *    Tv[] tvArr = new Tv[3];
 *    -> 길이가 3인 객체열을 생성했다.
 *    
 *    객체를 생성해서 배열의 각 요소에 저장
 *    tvArr[0] = new Tv();  -> 들어갈 수 있는 공간 생성됨
 *    tvArr[1] = new Tv();
 *    tvArr[2] = new Tv();
 *    
 *    Tv[] tvArr = {new Tv(), new Tv(), new Tv()};  ->객체가 많을 때는 for문 사용
 *    
 *    
 *    
 *     Tv[] tvArr = new Tv[100];
 *     for(int i = 0 ; i < tvArr.length ; i++){
 *     		tvArr[i] = new Tv();
 *     }    
 *     
 *     자료형 -> 배열 -> 구조체 -> +함수  
 *     
 *     클래스 : 사용자 정의 타입(자료형) byte, short, int, long, float, double, char, boolean 등
 *     
 *     전역/지역
 *     클래스변수, 인스턴스 변수 / 지역변수
 *     
 *    
 */


public class TxExam03 {
	
	public static void main(String[] args) {
		
		// 길이가 3인 Tv 객체 배열 선언 
		Tv[] tvArr = new Tv[3];  //주소값만 설정된 상태
		
		// Tv 객체를 생성해서 배열에 값을 저장함
		for(int i = 0 ; i < tvArr.length ; i++) {
			tvArr[i] = new Tv();  // 데이터가 들어갈 공간을 만들어줌
			tvArr[i].channel = i+10;
		}
		for(int i = 0 ; i < tvArr.length; i++) {
			tvArr[i].channelUp();
			System.out.println("tvArr["+i+"] : "+tvArr[i].channel);
		}
		
		
		
	}

}
