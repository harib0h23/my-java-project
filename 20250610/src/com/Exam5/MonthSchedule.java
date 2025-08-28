package com.Exam5;

import java.util.Scanner;

public class MonthSchedule {
	
	private int nDays;
	private Day[] days;
	private Scanner sc;
	
	public MonthSchedule(int nDays) {
		this.nDays = nDays;
		this.days = new Day[nDays];
		for(int i = 0 ; i < days.length; i++) {
			days[i] = new Day(); // 객체별로 공간을 만듬
		}
		sc = new Scanner(System.in);
	}

	public void input() { // 입력하는 메소드

		System.out.print("날짜(1 ~ 30)  : ");
		int day = sc.nextInt();
		System.out.print("할일(빈칸없이입력) : ");
		String work = sc.next();
		day--;

		if (day < 0 || day > nDays) {
			System.out.println("잘못 입력하셨습니다.");
			return;
		}
		days[day].set(work);
	}

	public void finish() {
		System.out.println("프로그램을 종료합니다.");
		System.exit(0);
	}

	public void view() {
		System.out.print("날짜(1 ~ 30)  : ");
		int day = sc.nextInt();
		day--;
		if (day < 0 || day > nDays) {
			System.out.println("잘못 입력하셨습니다.");
			return;
		}
		System.out.print((day + 1) + "일의 할일은 : ");
		days[day].show();

	}

	public void run() {
		System.out.println("이번달 스케줄 관리 프로그램");
		while (true) {
			System.out.print("할일(입력 :1, 보기 : 2, 종료 : 3) =>");
			int menu = sc.nextInt();
			switch (menu) {
			case 1:
				input();
				break;
			case 2:
				view();
				break;
			case 3:
				finish();
				break;
			default:
				System.out.println("메뉴에 없습니다.");
			}
			System.out.println();
		}
	}

	public static void main(String[] args) {

		MonthSchedule ms = new MonthSchedule(30);
		ms.run();

	}
}
