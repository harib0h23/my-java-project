package com.Exam;


/*
 *  문]
 *      임의의 정수를 입력받아 입력받은 수만큼의
 *      팩토리얼을 계산하는 프로그램을 구현하시오.
 *      
 *      <출력 결과>
 *      정수 입력 : 7
 *      7의 팩토리얼은 5040입니다.
 *       
 */

import java.util.*;

public class ForEx03 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("정수 입력 : ");
		int n = sc.nextInt();
		int sum = 1;

		for (int i = 1; i <= n; i++) {
			sum = sum * i;
		}
		System.out.printf("%d의 팩토리얼은 %d입니다", n, sum);
	}

}
