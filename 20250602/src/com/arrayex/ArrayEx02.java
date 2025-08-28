package com.arrayex;

/*
 *  문]
 *  
 *    임의의 숫자가 들어있는 배열의 숫자 데이터들 중
 *    짝수인 요소만 골라서 출력하고, 3의 배수인 요소를 출력하는 프로그램을 구현하시오.
 *    
 *    임의의 숫자 : 4 7 9 1 3 2 5 6 8
 *    <출력 결과>
 *    
 *    배열 전체 요소 출력 :
 *    4 7 9 1 3 2 5 6 8
 *    짝수 출력 :
 *    4 2 6 8
 *    3의 배수 출력 :
 *    9 3 6
 *     
 */

public class ArrayEx02 {
	public static void main(String[] args) {

		// 배열 선언 및 초기화
		int arr[] = { 4, 7, 9, 1, 3, 2, 5, 6, 8 };

		System.out.println("배열 전체 요소 출력");
		for (int i = 0; i < arr.length; i++)
			System.out.print(arr[i] + "\t");
		System.out.println("\n짝수 출력");
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 == 0)
				System.out.print(arr[i] + "\t");
		}
		System.out.println("\n3의 배수 출력");
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 3 == 0)
				System.out.print(arr[i] + "\t");
		}
		
		
		
	/*	int arr[] = { 4, 7, 9, 1, 3, 2, 5, 6, 8 };
		System.out.println("배열 전체 요소 출력");
		for (int temp : arr) {
			System.out.print(temp);
		}
		System.out.println();
		System.out.println("짝수 출력");
		for (int temp : arr) {        //  int temp는 루프 안에서 사용할 임시 변수를 선언 
		                                         -> : arr은 arr 배열의 각 요소를 차례대로 **temp에 대입**하여 루프를 실행하도록 지정			
			if (temp % 2 == 0) {
				System.out.print(temp);
			}
		}
		System.out.println();
		System.out.println("3의 배수 출력");
		for (int temp : arr) {
			if (temp % 3 == 0) {
				System.out.print(temp);
			}
		
		
		} */

		
		
		
	}

}
