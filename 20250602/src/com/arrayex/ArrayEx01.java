package com.arrayex;

/*
 *  배열이란 
 *    크기와 성격이 같은 일련의 원소들이 모여 공동의 집합구조를 갖는
 *    자료의 집합체를 의미한다.
 *    개별적인 자료형을 부여하지 않고 하나의 이름을 가지고 처리할 목적으로 사용한다.
 * 
 *  자바애서의 배열은 다음 순서에 의해서 사용된다.
 *    배열선언 --> 배열에 메모리 할당 --> 배열요소의 이용
 *    
 *  배열의 형식
 *    자료형[] 변수명; 또는 자료형 변수명[];  
 *    변수명 = new 자료형[배열의 크기]
 * 
 *  배열에 값을 대입
 *    변수명[인덱스] = 값;
 *    예) aa[0] = 10;
 * 
 */

public class ArrayEx01 {
	public static void main(String[] args) {

		//배열 선언
		int[] arr;
	//자료형[] 배열명;
		
		//메모리 할당
		arr = new int[10];
		
		int[] ar = {1,2,3,4,5,6,7,8,9,10};
		
		// 배열요소 사용(접근)
		arr[0] = 1;
		arr[1] = 2;
		arr[2] = 3;
		
/*노가다 방식
		System.out.println(arr[0]);
		System.out.println(arr[1]);
		System.out.println(arr[2]);
		System.out.println(arr[3]);
		System.out.println(arr[4]);
		System.out.println(arr[5]);
		System.out.println(arr[6]);
		System.out.println(arr[7]);
		System.out.println(arr[8]);
		System.out.println(arr[9]);
*/	

/* 대체1		
		for(int i = 0; i <10 ; i++) {
			System.out.println(arr[i]);
		}
*/
		
/* 대체2
		for(int temp : arr) {  //arr배열의 크기만큼 temp로 넘어가 출력을 반복함
			System.out.println(temp);
		}
*/
		
		System.out.println(arr.length);  //배열의 길이를 알 수 있음
		for(int i = 0; i<arr.length;i++) {  //arr배열의 길이만큼
			System.out.print(arr[i]+"   ");
		}
		
		
		
		
		
		
	}

}
