package com.objectex;

public class VariableEx {
	
	public void argsText(String ...n) {   // ...은 내부적으로 배열화 작업을 자동으로 해줌. Variable 가변적 (자바에서만 가능)
		for(int i = 0 ; i < n.length ; i++) {
			System.out.println("n["+i+"] : "+n[i]);			
		}System.out.println("===========");
	}
	
	
	
	
	public static void main(String[] args) {
		VariableEx ve = new VariableEx();
		ve.argsText("java", "DataBase");
		ve.argsText("100", "200", "300", "400");     // 배열의 길이를 자동적으로 조절함
		ve.argsText("100", "200", "300", "400", "500", "600", "700"); 
		
		
	}

}
