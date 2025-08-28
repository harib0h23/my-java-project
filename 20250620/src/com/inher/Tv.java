package com.inher;

public class Tv {  // Tv 객체(설계도이자 틀 )
	
	boolean power;
	int channel;
	
	void power() {
		power = !power;
	}

	void channelUp() {
		++channel;
	}
	
	void channerDown() {
		--channel;
	}
}
