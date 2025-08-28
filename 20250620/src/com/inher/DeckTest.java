package com.inher;

public class DeckTest {
	public static void main(String[] args) {
		
		Deck d = new Deck();
		Card c = d.pick(0);
		
		System.out.println(c);
		
		d.shuffle();  // 카드를 섞는다
		c = d.pick(0);  // 섞은 후 첫번째 카드를 뽑는다
		System.out.println(c);
		

		
	}
}
