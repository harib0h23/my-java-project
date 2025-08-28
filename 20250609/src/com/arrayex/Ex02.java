package com.arrayex;

/*


2차원배열을 이용하여 다음과 같이 출력하시오.

반복문을 이용하여 배열에 값을 저장한 후 
아래와 같이 출력되도록 프로그램을 구현하시오.
단 , 1번과 5번은 레기드 배열로 처리하시오.

 문 2]

  1  2  3  4  5
 10  9  8  7  6
 11 12 13 14 15
 20 19 18 17 16  모양을 출력하세요. 
 */

public class Ex02 {
	public static void main(String[] args) {
		
		int[][] arr = new int[4][5];
		int n = 1;
		
		// 배열에 값을 저장
		for(int i = 0 ; i < arr.length ; i++) {
			if(i % 2 == 0) {
				for(int j = 0 ; j <arr[i].length ; j++) {
					arr[i][j] = n++;
				}
			}else {
				for(int j = arr[i].length-1 ; j >= 0 ; j--) {
					arr[i][j] = n++;
				}				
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
