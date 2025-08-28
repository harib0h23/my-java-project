package com.inher;

public class Point {

	int x;
	int y;
	
	public Point(int x, int y) {
		this.x = x;
		this.y = y;
	}
	public Point() {
		this(0, 0); //위 생성자를 의미
	}
	
	String getXY() {
		// x와 y의 값을 문자열을 리턴
		return "("+x+","+y+")";
	}
	
	String getLocation()
	{
		return "x : "+x+"y :"+y;
	}
}
