package com.loop;

//구구단 만들기

public class ForEx05 {

	public static void main(String[] args) {

		for(int i = 2; i <=9 ; i++) {         //행
			for(int j = 1 ; j <=9 ; j++) {     //열
				//System.out.printf("%d * %d = %d%n",i, j, i*j);
				//System.out.printf("[%d, %d]", i,j); 				
				if(i==j) {  //구구단 중 같은 숫자 곱할 때만 표시해보기
					System.out.printf("[%d, %d]", i, j);
				}else {
					System.out.printf("%10c", ' ');   //같지 않은 값들은 빈칸(10개)으로
				}
			}
			System.out.println();
		}	
		
	}

}
