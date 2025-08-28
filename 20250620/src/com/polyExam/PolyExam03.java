package com.polyExam;

public class PolyExam03 {
	public static void main(String[] args) {
		
		Buyer b = new Buyer();
		Tv tv = new Tv();
		Computer com = new Computer();
		Audio au = new Audio();
		
		b.buy(tv);
		b.buy(com);
		b.buy(au);
		b.summary();
		System.out.println();
		
		b.refund(au);
		b.summary();
		
	}
}
