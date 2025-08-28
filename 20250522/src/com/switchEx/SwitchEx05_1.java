package com.switchEx;

import java.util.*;
		/*
		Scanner sc = new Scanner(System.in);
		System.out.print("가위(1) 바위(2) 보(3)! : ");
		int user = sc.nextInt();
		int com = (int)(Math.random()*3)+1;
		
		//System.out.println(user);
		System.out.println(com);
		
		//무승부를 0으로 놓고, 내가 이기면 1, 지면 -1
		switch (user-com) {
		case 2 : case - 1 :
			System.out.println("컴퓨터 승리!");
		break;
		case 1 : case -2 :
			System.out.println("사용자 승리!");
		break;
		case 0 :
			System.out.println("무승부");
		break;	}*/
		
		//if문으로 바꿔보기
		
		
public class SwitchEx05_1 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("가위(1) 바위(2) 보(3)! : ");
		int user = sc.nextInt();
		int com = (int)(Math.random()*3)+1;
		int g = 0;
		
		//System.out.println(user);
		System.out.println(com);
		
		g= user-com;
		
		if (g == 2 || g == -1 ? "컴퓨터 승리" : "")
		
	}

}
