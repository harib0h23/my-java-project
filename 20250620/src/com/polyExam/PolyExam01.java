package com.polyExam;

public class PolyExam01 {
	public static void main(String[] args) {
		
		Buyer b = new Buyer();
		
		b.buy(new Tv());
		b.buy(new Computer());

		System.out.println("현재 잔고 : "+b.money);
		System.out.println("현재 포인트 : "+b.bonusPoint);
		
		
	}

}
