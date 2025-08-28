package com.arrayex;

// 250606 과제풀이 5번

public class Ex05 {
	public static void main(String[] args) {
		int cnt = 4;
		int[][] arr = new int[4][];
		int n = 1;		
		
		for(int i = 0 ; i < arr.length ; i++) {
			arr[i] = new int[cnt-i];
			for(int j=0 ; j < arr[i].length ; j++) {
				arr[i][j] = n++;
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
