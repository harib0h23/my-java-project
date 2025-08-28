package com.polymorphism;

class A{
	
	private int x = 100;
	private int y = 200;

	public void setX(int x) {
		this.x = x;
	}

	public void setY(int y) {
		this.y = y;
	}
	
	public void disp() {
		System.out.println("x : "+x+", y : "+y);
	}
}

class B extends A{
	private int y = 300;
	
	private int z= 400;
	
	public void setY(int y) {
		this.y = y;
	}
	public void setZ(int z) {
		this.z = z;
	}
	
	@Override
	public void disp() {  //오버라이딩
		super.disp();
		System.out.println("y : "+y+", z : "+z);
	}
}

public class ABTest {
	public static void main(String[] args) {
		
		A a = new B();
		a.disp();
		System.out.println();
		
		a.setX(1);
		a.disp();
		System.out.println();
		
		a.setY(2); // y 값은 A클래스와 B클래스 모두 가지고 있기 때문에 
		// 오버라이딩 규칙에 의거해 B클래스 setY() 메소드가 실행된다.
		a.disp();
		
		//a.setZ(3); 불가함, 캐스팅 형변환   B에만 있는 메소드기 때문에 활용이 안됨
		//B b = new B();  이렇게 해야함.
		//b.setZ(3);
		//b.disp();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}
