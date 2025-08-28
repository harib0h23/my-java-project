package com.objectex;

//메소드 재활용성, 중복을 제거, 프로그램의 구조화

public class MethodClass02 {
	
    /* 메소드 형식
     * 	
     * 접근제한자 반환타입(형) 메소드이름(자료형 변수명, 자료형 변수명, ...)   <- 선언부
     * { <- 구현부
     *           메소드 호출시 수행되는 코드
     *       
     * -> }
     */
	
	// 메소드 정의 (메소드를 만들어 놓음) - 호출이 되지 않으면 아무 동작을 안함. 만들어져만 있음.
	public int add(int x, int y) { // <- 선언부
		int result = 0;
		// result = x+y;
		return result = x + y; // <- 구현부
	}

	public int sub(int x, int y) { // <- 선언부
		int result = 0;
		// result = x-y;
		return result = x - y; // <- 구현부
	}
	
	public String name(String na) {
		return "";  // return : 반환값이 있다
	}
	
	int i;  // <- 인스턴스변수
	
	
	
	static void print99dan() {  // void : 아무것도 없음을 의미(반환값이 없는 경우의 반환타입)
		for(int i = 2 ; i <=9 ; i++) {        // <- i는 지역(로컬)변수 
			for(int j = 1 ; j <=9 ; j++) {
				System.out.print(j+" * "+i+" = "+(j*i)+"\t");
			}
			System.out.println();
		}
		//return;
	}	
	
	/*   return
	 *   값을 돌려주다.
	 *   작업을 수행한 결과인 반환값을 호출한 메소드로 전달하게 되는데,
	 *   이 값에 타입은 반환타입과 일치하거나 적어도 자동 형변환이 가능한 것이여야 함.
	 */
	
	/*   지역변수(local variable)
	 *   메소드 내에 선언된 변수들은 그 메소드 내에서만 사용할 수 있다.
	 *   서로 다른 메소드라면 같은 이름의 변수를 선언해도 된다.
	 */
	
	/*   인자(argument) 와 매개변수(parameter)
	 *   메소드를 호출할 때 괄호 () 안에 지정해준 값들을 *인자* 또는 *인수* 라고 한다.   ex) 2, 3
	 *   인자의 개수와 순서는 호출된 메소드에 선언된 매개변수와 일치한다.                   ex) int x, int y
	 *   
	 *   (10, 2)  *인자*  -> int x, int y  *매개변수*  
	 */
	
	
	
	public static void main(String[] args) {
		
		MethodClass02 m = new MethodClass02();   //   <-- 메소드를 호출함
		//메소드 이름(값1, 값2, ... );  <-- 메소드를 호출하는 방법
		print99dan();  // <-- 메소드를 호출함(구구단을 출력)
		//m.add(2, 3);  // <-- 이 메소드에는 출력문이 없음
		System.out.println(m.add(2, 3));   //  <-- 해당메소드를 출력함		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
