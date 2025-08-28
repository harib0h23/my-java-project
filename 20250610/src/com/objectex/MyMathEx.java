package com.objectex;

class MyMath{
	int add(int a, int b) {  //선언부
		int result = a+b;  // 구현부
		return result;
	}
	
	long sub(long a, long b) {  //선언부
		long result = a-b;  // 구현부
		return result;
	}	
	
	long mul(long a, long b) {  //선언부       long a, long b 는 파라미터
		long result = a*b;  // 구현부
		return result;
	}
	
	long div(long a, long b) {  //선언부
		long result = a/b;  // 구현부
		return result;
	}
	
}

public class MyMathEx {
	public static void main(String[] args) {
		//static이 아니므로 객체를 만들어줌
		MyMath mm = new MyMath();
		long r1 =  mm.add(6, 7);   // 선언한 메소드 호출      6, 7 은 인자
		long r2 = mm.sub(10, 2);
		long r3 = mm.mul(2, 3);
		long r4 = mm.div(10, 2);   //자료형이 틀리면 안됨   int(4byte) < long(8byte) 이라 문제가 없음(자동형변환), 반대는 에러(강제형변환해줘야)
		
		System.out.println(r1);
		System.out.println(r2);
		System.out.println(r3);
		System.out.println(r4);
		
		//System.out.println(mm.add(6, 7));
		//System.out.println(mm.sub(10, 2));
		//System.out.println(mm.mul(2, 3));
		//System.out.println(mm.div(10, 2));		
		firstMethod();
	}

	static void firstMethod() {
		secondMethod();
	}
	
	static void secondMethod() {
		System.out.println("secondMethod()..");
	}	
	
	// 참조형 - 객체 클래스 배열
	
	
	
	
	
	
	
	
	
	
	
}
