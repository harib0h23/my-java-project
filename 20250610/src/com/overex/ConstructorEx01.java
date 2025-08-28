package com.overex;

/*
 *   생성자
 *     인스턴스가 생성될 때 호출되는 인스턴스 초기화 메소드
 *     인스턴스 변수의 초기화, 객체를 생성할 때 실행됨.
 *     
 *     인스턴스 초기화 : 인스턴스 변수들을 초기화 한다는 의미
 *     
 *   생성자의 조건
 *     1. 생성자의 이름은 클래스 이름과 같아야 한다.
 *     2. 생성자는 리턴값이 없다.
 *     
 *     생성자도 메소드이기 때문에 리턴값이 없다는 의미의 void를 붙여야 하지만,
 *     모든 생성자가 리턴값이 없으므로 void를 생략한다.
 *     void를 생략할 수 있게 한 것이다.
 */

class Data1{
	int value;
}


	/*public Data2() {
		
	}*/

class Data2{
	int value;
	public Data2(int x) {    //매개변수가 있는 생성자
		value = x;
	}
}

public class ConstructorEx01 {
	
	private int n;   // this.n 클래스변수
	
	public ConstructorEx01() {  //초기화의 목적
		n =10;
	}
	
	public ConstructorEx01(int n) { 
		this.n = n;    // (클래스 변수 = 매개변수)
	}	
	
	public ConstructorEx01(long n) {    //오버로딩
		this.n = (int)n;  // 클래스변수는 int 매개변수는 long 이므로 에러가 남. 형변환을 해줘야함.      
	}
	
	public ConstructorEx01(short s) {    //오버로딩
		this.n = s;
	}	 
	
	public void write() {
		System.out.println("n : "+n);
	}
	
	public static void main(String[] args) {
		
		Data1 d1 = new Data1();
		//Data2 d2 = new Data2();    <-- 값을 넣어주지 않으면 오류가 남.
		Data2 d2 = new Data2(10);   
		
		/* 기본 생성자가 컴파일러에 의해서 추가되는 경우
		 * 클래스에 정의된 생성자가 하나도 없을 때 뿐임
		 * 
		 */
		
		ConstructorEx01 c = new ConstructorEx01();
		c.n = 20;
		c.write();
		
		
		
		
		
		
	}

}
