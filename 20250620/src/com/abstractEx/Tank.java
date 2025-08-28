package com.abstractEx;

public class Tank extends Unit {
	/*
	 * int x, y; void move(int x, int y) {} void stop() {}
	 */
	@Override
	void move(int x, int y) {
		System.out.println("x : "+x+", y : "+y);

	}

	void changeMode() {
	}
}
