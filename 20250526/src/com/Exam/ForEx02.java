package com.Exam;

/*
 *  문] (for문)
 *      사용자로부터 임의의 정수를 입력받아 
 *      1부터 입력받은 수까지의 전체의 합계, 짝수의 합계, 홀수의 합계를 각각 출력하는 프로그램을 구현하시오.
 *      
 *       <출력 결과>
 *       정수 입력 : 59
 *       
 *       1~10까지의 합계 :
 *       1~10까지의 짝수의 합계 :
 *       1~10까지의 홀수의 합계 :
 *       
 *       1~20까지의 합계 :
 *       1~20까지의 짝수의 합계 :
 *       1~20까지의 홀수의 합계 :
 *       
 *       1~30까지의 합계 :
 *       1~30까지의 짝수의 합계 :
 *       1~30까지의 홀수의 합계 :
 *       
 *       1~40까지의 합계 :
 *       1~40까지의 짝수의 합계 :
 *       1~40까지의 홀수의 합계 :
 *       
 *       1~50까지의 합계 :
 *       1~50까지의 짝수의 합계 :
 *       1~50까지의 홀수의 합계 :
 *       
 *       1~59까지의 합계 :
 *       1~59까지의 짝수의 합계 :
 *       1~59까지의 홀수의 합계 :
 *       
 * 
 */

import java.util.*;

public class ForEx02 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("정수 입력 : ");
		int n = sc.nextInt();
		int sum = 0, even = 0, odd = 0; // 초기 값 0 적어줘야 함

		for (int i = 1; i <= n; i++) {
			sum += i; // 1부터 입력받는 수n까지 1씩 더하는 식
			if (i % 2 == 0) { // 짝수와 홀수를 나누어서 각각 합계를 구함
				even += i;
			} else {
				odd += i;
			}
			if (i % 10 == 0) { // 10의 배수로 잘라서 각각 출력
				System.out.printf("1~%d까지의 합계 : %d\n", i, sum);
				System.out.printf("1~%d까지의 짝수의 합 : %d\n", i, even);
				System.out.printf("1~%d까지의 홀수의 합 : %d\n", i, odd);
			} else if (i == n) { // 1부터 입력받은 수까지의 각각의 합계를 출력
				System.out.printf("1~%d까지의 합계 : %d\n", i, sum);
				System.out.printf("1~%d까지의 짝수의 합 : %d\n", i, even);
				System.out.printf("1~%d까지의 홀수의 합 : %d\n", i, odd);
			}
		}

	}

}
