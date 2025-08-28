package com.arraytwo;

/*
 *   다차원 배열을 활용하여 아래와 같이 출력되도록 프로그래밍 하시오.
 *   
 *   --------------------------------------------
 *   번호      국어	영어	수학	총점	평균
 *   --------------------------------------------
 *    1      	100	100	100	300	100.0
 *    2		20		20		20		60		20.0
 *    3		30		30		30		90		30.0
 *    4		40		40		40		120	40.0
 *    5		50		50		50    150	50.0
 *   --------------------------------------------
 *    총점		240	240	240	
 * 	  --------------------------------------------
 * 
 * 
 */

public class ArrayEx03 {
	public static void main(String[] args) {
		
		
		int[][] score = {
				{100, 100,100},
				{20, 20,20},
				{30, 30,30},
				{40, 40,40},
				{50, 50,50}	
				};
		
		//과목별 총점 변수선언
		int kortot = 0, engtot=0, mathtot=0;
		//각 개인별 총점과 평균 변수 선언
		int sum=0;
		float avg=0.0f;
		
		System.out.println("----------------------------------------");
		System.out.println("번호\t국어\t영어\t수학\t총점\t평균");
		System.out.println("----------------------------------------");
		
		for(int i = 0 ; i < score.length ; i++) {
			
			kortot += score[i][0];
			engtot += score[i][1];
			mathtot += score[i][2];              //각 과목별 점수 총점
			System.out.print(i + 1 + "\t");        // 번호 1, 2, 3, 4, 5 출력
			for (int j = 0; j < score[i].length; j++) {
				sum += score[i][j];                           // 개인별 총점 계산
				System.out.print(score[i][j] + "\t");       // 각 점수 출력
			}
			avg = sum/(float)score[i].length;        // 개인별 평균 계산
			System.out.print(sum+"\t"+avg);
			System.out.println();

		}
	System.out.println("----------------------------------------");
	System.out.printf("총점 : %4d %4d %4d %n", kortot, engtot, mathtot);

}

}
