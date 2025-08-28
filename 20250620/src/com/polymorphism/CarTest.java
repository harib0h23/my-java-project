package com.polymorphism;

public class CarTest {
	public static void main(String[] args) {
		
		FireEngine f;
		Ambulance a;
		
		// a = (Ambulance)f;
		// f = (FireEngine)a;
		// 에러 : 상속관계가 아닌 클래스 간의 형변환은 불가능!
		
		Car car = null;
		
		FireEngine fe = new FireEngine();
		FireEngine fe2 = null;
		fe.water();
		
		car = fe;  // 업캐스팅 (형변환이 생략됨)  car = (Car)fe
		// car = fe = new FireEngine(); 과 같음
		//car.water();  // 컴파일에러 ... Car클래스에 참조변수로 water()메소드를 호출할 수가 없다
		
		
		fe2 = (FireEngine)car;  // 다운캐스팅 (형변환 필수)
		fe2.water();
		
		
		
		System.out.println("=====================");
		//Car c = new Car();
		Car c = new FireEngine();
		Car c2 = null;
		FireEngine fee = null;
		
		c.dirve();
		fee = (FireEngine)c;
		// 컴파일은 에러 없음, 하지만 실행시 에러 발생
		// 형변환 오류 발생
		
		
		/*
		 * 컴파일할 때는 참조변수 간에 타입만 체크하기 때문에 
		 * 실행시 생성될 인스턴스 타입에 대해서는 전혀 알지 못함. 
		 * 그래서 컴파일 시에는 문제가 없지만 
		 * 실행 시에는 에러가 발생하여 비 정상+적인 종료를 한다.
		 */
		
		fee.dirve();
		c2 = fee;
		c2.dirve();
		
		
	}
}
