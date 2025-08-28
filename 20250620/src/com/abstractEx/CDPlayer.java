package com.abstractEx;

public class CDPlayer extends Player {
	
	@Override
	void play(int pos) {
		// TODO Auto-generated method stub
		
	}

	@Override
	void stop() {
		// TODO Auto-generated method stub
		
	}
	
	int currentTrack;
	
	void nestTrack() {
		currentTrack++;
	}
	
	void preTrack() {
		if(currentTrack>1) {
		currentTrack--;
		}
	}
	
	
}
