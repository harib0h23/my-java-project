package com.polyExam;

import java.util.Vector;

public class Buyer {  // 고객. 물건을 사는 사람
	
	int money = 1000;
	int bonusPoint = 0;
	
	// 구입한 제품을 저장하기 위한 배열 선언
	//Product[] item = new Product[10];
	//int i = 0;
	
	
	//구입한 제품을 저장하는 데에 사용할 Vector객체를 선언
	Vector<Object> item = new Vector<>();
		
	public void buy(Product p) {   //매개변수의 다형성
		if(money < p.price) {
			System.out.println("잔액 부족 - 구매불가");
			return ; 
		}
		
		// 가지고 있는 돈이 구입한 제품보다 많은 경우
		// 제품을 구매하고 보유한 돈은 차감된다.
		
		// 가지고 있는 돈에서 제품 가격을 뺀다.
		money -= p.price;
		
		bonusPoint += p.bonusPoint; // 제품 보너스포인트를 추가한다.
		//item[i++] = p;
		item.add(p);  // 구매한 제품을 Vector에 저장
		System.out.println(p+" 구입 완료");
	}
	
	// 구매한 제품이 불량 또는 마음에 안드는 경우 환불처리 기능
	public void refund(Product p) {
		if(item.remove(p)) {   // 구매한 제품을 Vector에서 제거함
			money += p.price;
			bonusPoint -= p.bonusPoint;
			System.out.println(p+"을/를 반품처리함");
		//환불에 성공
		}else {  // 환불에 실패
			System.out.println("구매한 제품 중 해당 제품이 존재하지 않습니다.");
		}
	}
	
	// 구매한 물품에 대한 정보를 요약
	public void summary() {
		// 구입한 물품의 가격합계
		int sum = 0;
		// 구입한 물품 목록
		String itemList = "";

		if(item.isEmpty()) {  //null 인지 아닌지
			System.out.println("구매한 제품이 존재하지 않습니다");
			return ;
		}	
		
		// 반복문을 이용해서 구입한 물품의 총 가격과 목록을 만듬.
		
		/*
		 * for(int i = 0 ; i < item.length; i++) { if(item[i] == null) break; sum +=
		 * item[i].price; //itemList += item[i]+"  "; itemList += (i==0) ? " "+item[i] :
		 * ","+item[i]; }
		 */
		
		for(int i = 0 ; i < item.size(); i++) {
			Product p = (Product)item.get(i);
			sum += p.price;
			itemList += (i==0) ? " "+p : ","+p;
		}
		System.out.println("구입하신 물품의 총 금액은 "+sum+"만원 입니다.");
		System.out.println("구입하신 제품은 "+itemList+"입니다.");
	}
	
	
	

}
