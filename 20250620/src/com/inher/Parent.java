package com.inher;

import java.io.IOException;
import java.sql.SQLException;

/*
 *   상속
 *   
 *   기존 클래스를 재사용하여 새로운 클래스를 작성하는 것이다.
 *   새로 작성하고자 하는 클래스의 이름 뒤에 
 *   상속받고자 하는 클래스의 이름을 키워드 'extends'와 함께 작석해 주면 된다.
 *   
 *   
 *   상속 관계에서의 두 클래스의 용어
 *   
 *   조상클래스 : 부모클래스(parent), 상위클래스(super), 기반클래스(base)
 *   자손클래스 : 자식클래스(Child), 하위클래스(Sub), 파생된 클래스(derived)
 */


public class Parent {
	
	int age;
	int x = 10;
	
	
	void parentMethod() throws IOException, SQLException{
		
	}
}
