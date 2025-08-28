package com.excp;

public class ExceptionEx05 {

	public static void main(String[] args) {
		try {
		throw new RuntimeException("고의로 예외를 발생시켰음");
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
