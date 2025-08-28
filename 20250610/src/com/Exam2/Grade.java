package com.Exam2;

import java.util.*;

public class Grade {

	private int a;
	private int b;
	private int c;
	private int avg;
	
	Grade(int a, int b, int c){
		this.a = a;
		this.b = b;
		this.c = c;
	}
	
	int average() {
		avg = (a+b+c) / 3;
		return avg;
	}
	 
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("국어, 영어, 수학 순으로 3개의 점수 입력 : ");
		int kor = sc.nextInt();
		int eng = sc.nextInt();
		int mat = sc.nextInt();
		
		Grade me = new Grade(kor, eng, mat);
		System.out.println("평균은 "+me.average());
				
	}

	
}
