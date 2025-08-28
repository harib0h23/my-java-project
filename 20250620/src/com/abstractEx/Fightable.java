package com.abstractEx;

public interface Fightable extends Movable, Attackable {   // 같은 동급끼리(class끼리 interface끼리)는 상속(extends)
	@Override
	default void attack(Unit u) {
		// TODO Auto-generated method stub
		
	}
	@Override
	default void move(int x, int y) {
		// TODO Auto-generated method stub
		
	}
}
