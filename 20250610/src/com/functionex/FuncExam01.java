package com.functionex;

/* 
 *   문]
 *       1번을 누르면 두 개의 숫자를 입력받아 그 중 큰 수를 출력하는 기능을 구현하고,
 *       aaa
 *       2번을 누르면 두 수를 입력받아 두 사이의 합게를 구하여 출력하는 기능을 구현하고,
 *       bbb
 *       3번을 누르면 세 개의 수를 입력받아 큰 순서대로 나열하고,
 *       ccc
 *       4번을 누르면 종료하는 프로그램을 구현하시오.
 *       finish
 */

import java.io.*;

public class FuncExam01 {
	public static int aaa() throws IOException{	
	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));	
		System.out.print("첫번째 수 : ");
		int a = Integer.parseInt(br.readLine());
		System.out.print("두번째 수 : ");
		int b = Integer.parseInt(br.readLine());
		
		if(a > b) {
			return a;
		}
		return b;
	}
	
	public static int bbb() throws IOException{	
	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));	
		System.out.print("첫번째 수 : ");
		int a = Integer.parseInt(br.readLine());
		System.out.print("두번째 수 : ");
		int b = Integer.parseInt(br.readLine());
		
		int sum = 0;
		
		if(a>b) {
			a = a^b;
			b= b^a;
			a= a^b;			
		}
		
		for(int i = a ; i <= b; i++) {
			sum += i ;
		}
		System.out.println(a+"~"+b+" 사이의 합계 : "+sum);
		return sum;
	}	
	
	public static String ccc(int x, int y, int z){	
		
		if(y >= x && y >= z) {
			int imsi = x;
			x = y;
			y = imsi;
		}else if(z >= x && z>=y) {
			int imsi = x;
			x= z;
			z= imsi;
		}
		if(z>=y) {
			int imsi = y;
			y= z;
			z = imsi;
		}
		String abc = x + ">=" +y+">="+z;
		return abc;
		
		
	}
	
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));	

		int x = 0;
		
		while(true) {
			System.out.print("1 : 최대 수 2 : 사이 합 3 : 수 나열 4 : 종료 =>");
			x = Integer.parseInt(br.readLine());
			
			switch(x) {
			case 1:
				System.out.println("둘 중 최대 수는 "+aaa()+"입니다.");
				break;
			case 2:
				System.out.println(bbb());
				break;
			case 3:
				System.out.print("첫번째 수 : ");
				int fistSu = Integer.parseInt(br.readLine());
				System.out.print("두번째 수 : ");
				int secondSu = Integer.parseInt(br.readLine());
				System.out.print("세번째 수 : ");
				int thirdSu = Integer.parseInt(br.readLine());
				String str = ccc(fistSu,  secondSu, thirdSu);
				System.out.println("큰 순으로 나열하면 "+str);
				break;
			case 4:
				break;
				default :
					System.out.println("잘못 입력하셨습니다.");
					
					break;
			}
			System.out.println();
			
		}
		
		
		
	}
	
	
	
	
	
	
	

}
