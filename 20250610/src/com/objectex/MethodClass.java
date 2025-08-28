package com.objectex;

/* 
 *  메소드
 *  특정작업을 수행하는 일련의 문장을 하나로 묶은 것을 의미함
 *  기본적으로 수학의 함수와 유사하다.
 *  
 *  Math.sqrt() -> 제곱근 -> 4.0 을 입력 하면 결과 -> 
 *  
 *  *메소드를 사용하는 이유*
 *  1. 높은 재사용성
 *  2. 중복된 코드 제거
 *  3. 프로그램을 구조화  
 *  
 */


public class MethodClass {
	
	static void printArr(int[] numArr) {  // "함수를 정의했다."
		for(int i =0 ; i < 10 ; i++) {
			System.out.print(numArr[i]+"\t");
		}	
		System.out.println();
	}
	
	static void intiArr(int[] numArr) {   //배열을 메인에서 만들어 놓고 
		
		for(int i =0 ; i < 10 ; i++) {
			numArr[i] = (int)(Math.random()*10);
		}
	}
	
	public static void main(String[] args) {
		/*
		 int[] arr = new int[10];
		
		for(int i =0 ; i < 10 ; i++) {
			arr[i] = (int)(Math.random()*10);
		} */
		
		
		int[] arr = new int[10];
		intiArr(arr);
		printArr(arr);  // "함수를 호출했다."
		printArr(arr);
		printArr(arr);
		
		
		
		/*
		for(int i =0 ; i < 10 ; i++) {
			System.out.print(arr[i]+"\t");
		}
	
		System.out.println();
		
		for(int i =0 ; i < 10 ; i++) {
			System.out.print(arr[i]+"\t");
		}
		
		System.out.println();
		
		for(int i =0 ; i < 10 ; i++) {
			System.out.print(arr[i]+"\t");
		}
		*/
	}

}
