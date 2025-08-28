package com.functionex;

import java.io.*;

public class FuncExam02_s {
	
	public static int plus(int a, int b) {
		return a + b;
	}
	public static int minus(int a, int b) {
		return a - b;
	}
	public static int multi(int a, int b) {
		return a * b;
	}
	public static int div(int a, int b) {
		return a / b;
	}
	public static int per(int a, int b) {
		return a % b;
	}
	public static void disp(int a, char b, int c, int d) {
		System.out.println();
		System.out.println(a+" "+b+" "+c+"="+d);
	}
	
	
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));	

		int su1, su2, res = 0;
		char yon;
		
		System.out.print("첫 번째 수 :");
		su1 = Integer.parseInt(br.readLine());
		
		do {
			System.out.print("연산자 입력 : ");
			yon = (char)System.in.read();
			System.in.read();    // 엔터값을 빼줌
			System.in.read();
		}while(yon != '+' && yon !='-' &&yon != '*'&&yon !='/' &&yon != '%');
		
		System.out.print("두 번째 수 :");
		su2 = Integer.parseInt(br.readLine());
		
		switch(yon) {
		case '+' :
			res = plus(su1, su2);
			break;
		case '-' :
			res = minus(su1, su2);
			break;
		case '*' :
			res = multi(su1, su2);
			break;
		case '/' :
			res = div(su1, su2);
			break;
		case '%' :
			res = per(su1, su2);
			break;		
		}
		
		//출력 메소드 호출
		disp(su1, yon, su2, res);
		
		
		
	}
	
	

}
