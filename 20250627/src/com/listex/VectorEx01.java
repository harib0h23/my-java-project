package com.listex;

import java.util.*;
public class VectorEx01 {

	public static void main(String[] args) {
		
		//Vector v = new Vector(1,1);   크기는 1인데 하나씩 늘어난다는 의미
		Vector v = new Vector(5);  // 용량이 5인 Vector를 생성함
		v.add("1");
		v.add("2");
		v.add("3");
		print(v);
		System.out.println();
		
		//빈공간 2개 없애기
		v.trimToSize();
		print(v);
		System.out.println();
		
		v.ensureCapacity(6);  // 크기(공간Capaciry)를 다시 설정함		
		print(v);
		System.out.println();
		
		v.setSize(7);  //new size를 설정함
		print(v);
		System.out.println();
		
		v.clear();  // 데이터만 지워지고 크기(Capacity)는 그대로임
		print(v);
		
	}
	
	//출력용
	public static void print(Vector v) { 
		System.out.println(v);
		System.out.println("size : "+v.size());
		System.out.println("capacity : "+v.capacity());
		
		
	
	}
	
	
	
	
	
}

