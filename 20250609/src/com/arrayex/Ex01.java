package com.arrayex;

/* 250606 과제풀이 1번

2차원배열을 이용하여 다음과 같이 출력하시오.

반복문을 이용하여 배열에 값을 저장한 후 
아래와 같이 출력되도록 프로그램을 구현하시오.
단 , 1번과 5번은 레기드 배열로 처리하시오.
  
  문 1] 
  
  1
  2  3
  4  5  6
  7  8  9  10  모양을 출력하세요.

 */

public class Ex01 {
	public static void main(String[] args) {
		
		int[][] arr = new int[4][];
		int n = 1;
		
		//배열에 값을 저장
		
		for(int i = 0 ; i < arr.length ; i++) {
			arr[i] = new int[i+1];
			for(int j=0 ; j < arr[i].length ; j++) {
				arr[i][j] = n++;
			}
		}
		
		//배열에 저장된 값을 출력
		for(int i = 0 ; i < arr.length ; i++) {
			for(int j=0 ; j < arr[i].length ; j++) {
				System.out.print(arr[i][j]+"\t");
			}
			System.out.println();
		}		
		
		
		
	}

}
