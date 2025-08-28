package com.variable;

/*
 *    shift연산자 (left, right)
 * 	        값을 2진수로 바꾼 후 왼쪽 혹은 오른쪽으로 비트수를 이동함
 * 			'>>:오른쪽, <<:왼쪽' 으로 이동함
 * 			이동한 빈자리는 0으로 채운다
 * 
 * 		비트연산자는 무조건 2진수로 바꾼다
 * 		
 * 
 */

public class OperEx03 {

	public static void main(String[] args) {
		int i = 10;
		int j = i>>2; //10나누기 2의2승
		
		System.out.println("i : "+i);
		System.out.println("j : "+j);
	
	
	
	}

}
