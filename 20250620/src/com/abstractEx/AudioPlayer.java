package com.abstractEx;

public class AudioPlayer extends Player {
	
	// 구체화 . 상속을 통해 클래스를 구현한다. 또는 확장하는 작업을 의미함
	
	@Override
	void play(int pos) {
		// TODO Auto-generated method stub
		System.out.println("노래 재생");
	}
	
	
	@Override
	void stop() {
		// TODO Auto-generated method stub
		System.out.println("노래 멈춤");
	}
}
