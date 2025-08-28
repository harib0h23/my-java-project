package Com.ioex;

import java.util.Scanner;

/*
 * 문]
 *    Scanner 클래스로 이름, 도시, 나이, 체중, 독신 여부를 입력받고 
 *    출력하는 프로그램을 구현하시오
 *    
 *    문자열 : 이름, 도시
 *    정수 : 나이
 *    실수 : 체중
 *    논리(boolean) : 독신여부
 */


public class Exam01 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		String name, capital;
		int age;
		float weight;
		boolean marriage;
		
		System.out.print("이름 :");
		name = sc.next();
		
		System.out.print("도시 :");
		capital = sc.next();	
		
		System.out.print("나이 :");
		age = sc.nextInt();
		
		System.out.print("체중 :");
		weight = sc.nextFloat();
		
		System.out.print("독신 여부 :");
		marriage = sc.nextBoolean();

		System.out.println(name+" "+capital+" "+age+" "+weight+" "+marriage);
		
	}

}
