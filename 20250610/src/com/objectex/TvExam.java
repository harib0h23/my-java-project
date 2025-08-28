package com.objectex;

//클래스가 분리되어있는 상태에서는 private는 접근이 안됨.

//public은 어디서든 접근 가능

public class TvExam {
	public static void main(String[] args) {
		
		//Tv 인스턴스를 참조하기 위한 참조변수 t를 선언함.
		Tv t;
		//Tv 인스턴스 생성
		t = new Tv();
		System.out.println(t); // --------이것만으로 데이터를 저장할 수 없음.
		// Tv 인스턴스의 멤버변수 channel의 값을 7로 설정함.  //세모모양은 만든 변수,메소드
		t.setChannel(7);
		// Tv 인스턴스의 메소드 channelUp() 을 호출한다.
		t.channelUp();   // --> 메소드 호출
		System.out.println("현재 채널은 "+t.getChannel()+"입니다."); 
		
		
		
		
		
		
		
		
	}

}
