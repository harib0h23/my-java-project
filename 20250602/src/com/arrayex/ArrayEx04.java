package com.arrayex;

/*
 *  문]
 *      입력받은 인원수만큼 학생이름과 전화번호를 입력받고,
 *      입력받은 내용을 전체 출력하는 프로그램을 구현하시오.
 *      단, 배열로 작성하시오.
 *      
 *      입력처리할 학생 수 : 3
 *      이름 전화번호 입력(1)[공백구분] : 가길동 010-1111-1111
 *      이름 전화번호 입력(2)[공백구분] : 나길동 010-2222-2222
 *      이름 전화번호 입력(3)[공백구분] : 다길동 010-3333-3333
 *      
 *      전체 학생 수 : 3
 *      이름    전화번호
 *      가길동  010-1111-1111
 *      나길동  010-2222-2222
 *      다길동  010-3333-3333
 *      
 *      
 */

import java.util.*;
public class ArrayEx04 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("입력처리할 학생 수 : ");
		int n = sc.nextInt();
		String name[] = new String[n];
		String tel[] = new String[n];

		for (int i = 0; i < n; i++) {
			System.out.printf("이름 전화번호 입력(%d)[공백구분] : ",i+1);
			name[i] = sc.next();
			tel[i] = sc.next();			
		}
		
		System.out.println("전체 학생 수 : "+n);
		System.out.println("이름\t전화번호");
		for(int j=0 ; j<n;j++) {
			System.out.println(name[j]+"\t"+tel[j]);
		}
		
		
	}

}
