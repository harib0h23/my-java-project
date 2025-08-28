package com.abstractEx;

public abstract class AbstractPlayer extends Player {
	@Override
	void play(int pos) {   // 필요한 것만 오버라이딩
		System.out.println("또 놀자");
	}

}
