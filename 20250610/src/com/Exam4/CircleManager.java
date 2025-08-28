package com.Exam4;

import java.util.*;

class Circle {

	private double x, y;
	private int radius;

	public Circle(double x, double y, int radius) {
		this.x = x;
		this.y = y;
		this.radius = radius;// x, y, radius 초기화
	}

	public void show() {
		System.out.printf("(%.1f, %.1f)%d\n", x, y, radius);
	}
}

public class CircleManager {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Circle c [] = new Circle[3];
		for (int i = 0 ; i < c.length ; i++){
			System.out.print("x, y, radius >>");
			double x = sc.nextDouble();//x 값 입력
			double y = sc.nextDouble();//y 값 입력
			int radius = sc.nextInt();//반지름 입력
			c[i] = new Circle(x, y, radius);  //Circle 객체 생성
		}
		for(int i = 0 ; i < c.length ; i++){
			c[i].show();
			
		}

	}
}
