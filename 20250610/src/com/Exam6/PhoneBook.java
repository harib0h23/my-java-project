package com.Exam6;

import java.util.*;

public class PhoneBook {
	
	
	private Scanner sc;
	private Phone[] p;	
	
	public PhoneBook() {
		sc = new Scanner(System.in);
	}
		
	public void input() {   //입력기능의 메소드
		
		System.out.print("인원 수 : ");
		int n = sc.nextInt();
		
		p = new Phone[n]; //n명을 저장할 배열 선언  
		
		for(int i = 0 ; i < p.length ; i++) {			
			System.out.print("이름과 전화번호(이름과번호는 빈칸없이 입력) : ");
			String name = sc.next();
			String tel = sc.next();			
			p[i] = new Phone(name,tel);  //클래스에 값 각각 저장
		}
		System.out.println("저장되었습니다.");
	}
	
	public String search(String name) {
		
		for(int i = 0 ; i < p.length ; i++) {			
			if(p[i].getName().equals(name)) { //검색한 이름과 phone클래스에 저장한 이름이 같은지 확인
			 return p[i].getTel();			// 검색한 이름의 전화번호를 반환
			}
		}
		return null;
	}
	
	public void run() {   //실행기능의 메소드
		
		/*
		 * System.out.print("인원 수 : "); int n = sc.nextInt();
		 * 
		 * p = new Phone[n]; //n명을 저장할 배열 선언
		 * 
		 * for(int i = 0 ; i < p.length ; i++) {
		 * System.out.print("이름과 전화번호(이름과번호는 빈칸없이 입력) : "); String name = sc.next();
		 * String tel = sc.next(); p[i] = new Phone(name,tel); //클래스에 값 각각 저장 }
		 * System.out.println("저장되었습니다.");
		 */
		
		input();
		
		while(true) {
		
			System.out.print("검색할 이름 : ");
			String name = sc.next();
			if(name.equals("그만")) {
				System.out.println("프로그램을 종료합니다.");
				break;
			}
			String tel = search(name);
			if(tel == null) {
				System.out.println(name+"이 없습니다.");
			}else {
				System.out.println(name+"의 전화번호는 "+tel+"입니다");
			}		
		}	
	}
	
	public static void main(String[] args) {
		
		PhoneBook pe = new PhoneBook();
		pe.run();
		// == new PhoneBook().run();
		
		}
		
}
