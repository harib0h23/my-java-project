package com.arraytwo;

/*
 *   레기드 배열 = 가변배열, 비정형배열
 *      :   전체 배열의 크기 중 마지막 차수의 길이를 지정하지 않고
 *        다른 길이의 배열을 생성하는 것을 의미한다.
 *        즉, 고정형태가 아닌 보다 유동적인 것을 가변배열이라고 한다.
 *        
 *        ex)
 *           int[][] arr= new int[5][];      <-- 행만 지정하고 열은 지정하지 않음.
 *           arr[0] = new int[4];            <-- 행이 5개 열은 다 제각각
 *           arr[1] = new int[2];
 *           arr[2] = new int[3];
 *           arr[3] = new int[5];
 *           arr[4] = new int[3];
 */

public class ArrayEx06 {
	
	public static void main(String[] args) {
		
		int[][] arr = {
				{100,100,100,100,},
				{70, 70},
				{100, 90, 90},
				{100, 80, 80, 90, 100},
				{100, 60, 60}			
		};
		
		int sum;
		
		for(int i = 0; i < arr.length;i++) {
			sum = 0;   //행이돌때마다 값초기화 해야함
			for(int j = 0; j <arr[i].length;j++) {
				System.out.print(arr[i][j]+"\t");
				sum += arr[i][j];
				
			}
			System.out.print(sum);  //위치중요
			System.out.println();
		}
		
		
	}

}
