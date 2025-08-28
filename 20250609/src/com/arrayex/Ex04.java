package com.arrayex;

/*
2차원배열을 이용하여 다음과 같이 출력하시오.

반복문을 이용하여 배열에 값을 저장한 후 
아래와 같이 출력되도록 프로그램을 구현하시오.
단 , 1번과 5번은 레기드 배열로 처리하시오.

 문 4]

  1  5  9 13 17
  2  6 10 14 18
  3  7 11 15 19
  4  8 12 16 20  모양을 출력하세요.
  
 */


public class Ex04 {
	public static void main(String[] args) {

		
		int cnt_i = 4;
		int cnt_j = 5;
		int[][] arr = new int[cnt_i][cnt_j];
		
		// 배열에 값을 저장
		// 행
		for(int i = 0 ; i < arr.length ; i++) {

				for(int j = 0 ; j <arr[i].length ; j++) {
					// 1. 숫자는 하나씩 증가함.
					// 2. 행의 시작은 행인덱스+1, 열의 시작은 행의 크기 * 열의 인덱스
					arr[i][j] = (i +1) + (cnt_i * j);					
				}				
			}		
		
		for(int i = 0 ; i < arr.length ; i++) {
			for(int j=0 ; j < arr[i].length ; j++) {
				System.out.print(arr[i][j]+"\t");
			}
			System.out.println();
		}			
		
	
	}

}
