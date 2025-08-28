package com.overex;
	
	class OverloadingEx{
		
		public void print() {
			System.out.println("인자 없는 메소드...");
		}
		/*
		public int print() {  //오버로딩 불가
			return;
		}*/
		
		public void print(short val) {
			System.out.println("short...");
		}		
		
		public void print(int val) {
			System.out.println("int...");
		}			

		public void print(long val) {
			System.out.println("long...");
		}
		
		public void write(int val) {
			System.out.println("int...");
		}	
		
		public void write(long val) {         //<-- 기본자료형
			System.out.println("long...");
		}			

		public void write(Long val) {             //<-- 객체
			System.out.println("Long...");
		}			
		
		}
		
public class OverloadingEx02 {
		
	public static void main(String[] args) {
		
		OverloadingEx oe = new OverloadingEx();
		short s= 10;
		short ss = 10;
		int i = 10;
		long l = 10;
		
		oe.print();
		oe.print(s);
		oe.print(i);
		oe.print(l);
		
		oe.write(s);
		oe.write(ss);
		oe.write(i);
		oe.write(l);
		
		
		
		
		
		
	}

}
