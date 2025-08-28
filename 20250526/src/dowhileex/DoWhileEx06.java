package dowhileex;

/*
 *   문]
 *       국어, 영어, 수학 점수를 입력받아 총점과 평균을 구하고,
 *       학점을 판정하는 프로그램을 구현하시오.
 *       단, do~while문 사용
 *           점수의 범위는 100점을 벗어나지 못함. (100을 넘길경우 다시 입력할 수 있게함)
 *           평균은 소수점 이하 세자리까지 표시함.
 */

import java.util.*;
public class DoWhileEx06 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int a, b, c, sum;
		
		do {
			System.out.print("국어 점수 입력 : ");			
			a = sc.nextInt();
		}
		while(a<0 || a>100);		
		do {
			System.out.print("영어 점수 입력 : ");			
			b = sc.nextInt();
		}
		while(b<0 || b>100);		
		do {
			System.out.print("수학 점수 입력 : ");			
			c = sc.nextInt();
		}
		while(c<0 || c>100);		
		
		sum = a+b+c;
		float avg = sum / 3.0f;
		float hak;
		switch((int)(avg/10)) {
		case 10 :
		case 9:
			hak = 'A';
			break;
		case 8 :
			hak = 'B';
			break;		
		case 7 :
			hak = 'C';
			break;	
		case 6 :
			hak = 'D';
			break;
		default :
		 hak = 'F';
		}
		System.out.println("총점 : "+sum);
		System.out.printf("평균 : %.3f\n", avg);
		System.out.println("");
		
		
	}

}
