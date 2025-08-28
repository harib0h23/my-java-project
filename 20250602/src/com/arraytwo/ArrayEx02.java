package com.arraytwo;

public class ArrayEx02 {
	public static void main(String[] args) {
		
		int[][] score = {
				{100, 100,100},
				{20, 20,20},
				{30, 30,30},
				{40, 40,40},
				{50, 50,50}				
		};                              //배열의 초기화
		
		/*
		for(int i=0; i<score.length;i++) {
			for(int j=0;j<score[i].length;j++) {
				System.out.print(score[i][j]+"\t");
			}
			System.out.println();
		}*/
		int sum = 0;
		for(int[] temp : score) {  // score의 각 요소(1차원배열의 주소)들을 1차원 배열인 temp에 순차적으로 저장
			for(int i : temp) {             // temp에 1차원 배열을 가리키는 참조변수
				System.out.print(i+"\t");
				sum +=i;
			}
			System.out.println();
		}
		System.out.println("합계 : "+sum);
		
		
	}

}
