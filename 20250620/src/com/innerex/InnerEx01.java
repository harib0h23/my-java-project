package com.innerex;



public class InnerEx01 {

	class InstanceInner {
		int iv = 100;
		// static int cv = 100; // 에러
		final static int CONST = 100; // final 은 상수 static 허용

	}

	static class StaticInner {
		int iv = 200;
		static int cv = 200;
	}

	void myMethod() {
		class LocalInner {
			int iv = 300;
			// static int cv = 300; static 불가
			final static int CONST = 100; // 상수임으로 static가능
		}
	}

	public static void main(String[] args) {
		System.out.println(InstanceInner.CONST);
		System.out.println(StaticInner.cv);

	}
}
