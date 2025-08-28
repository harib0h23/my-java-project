package com.objectex;

public class CardExam {
	public static void main(String[] args) {
		
		System.out.println("Card.width : "+Card.width);
		System.out.println("Card.height : "+Card.height);		
		/* 클래스 변수는 객체 생성없이 클래스이름.변수로 직접 사용 가능하다.
		 */
		
		Card c1 = new Card(); // heart
		c1.kind = "Heart";
		c1.number = 7;     // 인스턴스 변수 값 설정
		
		Card c2 = new Card(); // spade
		c2.kind = "spade";
		c2.number = 4;    // 인스턴스 변수 값 변경
		
		System.out.println("c1 은 "+c1.kind+", "+c1.number+"이며, 크기는 "+c1.width+c1.height); // static은 인스턴스명 클래스명 다 접근가능
		System.out.println("c2 은 "+c2.kind+", "+c2.number+"이며, 크기는 "+c2.width+c2.height);		
		System.out.println("c1의 width와 height을 각각 50, 80으로 변경하시오.");
		c1.width = 50;
		c1.height = 80;
		c2.width = 150;
		c2.height = 180;		 //마지막 값으로 출력됨
		
		System.out.println("c1 은 "+c1.kind+", "+c1.number+"이며, 크기는 "+c1.width+c1.height); // static은 공통. 똑같이 바뀜
		System.out.println("c2 은 "+c2.kind+", "+c2.number+"이며, 크기는 "+c2.width+c2.height);			
		
		/* 인스턴스 변수는 인스턴스(객체)가 생성될때 마다 생성되므로
		 * 인스턴스마다 각기 다른 값을 유지할 수 있지만,
		 * 클래스 변수는 모든 인스턴스가 하나의 저장공간을 공유하므로 항상 공통된 값을 갖는다.
		 */

		
	}

}
