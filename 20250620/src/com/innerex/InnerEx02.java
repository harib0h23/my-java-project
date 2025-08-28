package com.innerex;

public class InnerEx02 {

	class InstanceInner{}
	static class StaticInner{}
	
	
	// 인스턴스 멤버 간에는 서로 직접 접근이 가능함
	InstanceInner iv = new InstanceInner();
	// static 멤버 간에는 서로 직접 접근이 가능함
	static StaticInner cv = new StaticInner();
	
	static void staticMethod() {
		// static 멤버는 인스턴스 멤버에 직접 접근이 불가
		//StaticInner obj1 = new InstanceInner();
		StaticInner obj2 = new StaticInner();
		
		InnerEx02 outer = new InnerEx02();
		InstanceInner obj1 = outer.new InstanceInner();
		// 인스턴스 클래스는 외부 클래스 먼저 생성해야 내부 클래스에 접근이 가능함
		
	}
	
	void instanceMethod() {
		// 인스턴스 메소드에서는 인스턴스 멤버와 static 멤버 모두 접근이 가능함
		InstanceInner obj1 = new InstanceInner();
		StaticInner obj2 = new StaticInner();
		
		//LocalInner lv = new LocalInner();
		// 메소드 내에 지역적으로 선언된 내부클래스는 외부에서 접근할 수 없음
	}
	
	void myMethod() {
		class LocalInner{}
		LocalInner lv = new LocalInner();
	}
	
	
	
}
