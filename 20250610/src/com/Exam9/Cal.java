package com.Exam9;

import java.util.*;

public class Cal {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		while (true) {

			System.out.print("두 정수와 연산자 입력 : ");
			int a = sc.nextInt();
			int b = sc.nextInt();
			char ch = sc.next().charAt(0);

			switch (ch) {
			case '+':
				Add ad = new Add();
				ad.setValue(a, b);
				System.out.println(ad.calculate());
				break;
			case '-':
				Sub su = new Sub();
				su.setValue(a, b);
				System.out.println(su.calculate());
				break;
			case '*':
				Mul mu = new Mul();
				mu.setValue(a, b);
				System.out.println(mu.calculate());
				break;
			case '/':
				Div di = new Div();
				di.setValue(a, b);
				System.out.println(di.calculate());
				break;
			default:
				System.out.println("입력 오류");
				System.exit(0);
				break;
			}
		}
	}

}
