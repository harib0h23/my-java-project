package com.listex;

import java.util.*;
public class LinkedListEx {

	private static final String color1[] = {"검정", "노랑", "초록", "파랑", "주황", "연두"};
	private static final String color2[] = {"분홍", "빨강", "흰색", "남", "보라"};
	
	public LinkedListEx() {
		
		List<String> list1 = new LinkedList<>();
		List<String> list2 = new LinkedList<>();
		
		for(String color : color1) {
			list1.add(color);
		}
		for(String color : color2) {
			list2.add(color);
		}
		
		//1에 2 추가하기
		list1.addAll(list2);
		list2 = null;		
		printList(list1);
		
		System.out.print("\n Deleting elements 4 to 6");
		removeList(list1, 4, 7);
		printList(list1);
		
		printReversedList(list1);

	}
	
	// 출력
	public void printList(List<String> list) {
		System.out.print("\n list :");
		for(String color : list) {
			System.out.printf(" %s ", color);
		}
		System.out.println();
	}
	// 제거
	public static void removeList(List<String> list, int start, int end) {
		list.subList(start, end).clear();
	}
	// 역순 출력
	public static void printReversedList(List<String> list) {
		ListIterator<String> it = list.listIterator(list.size());
		System.out.println("\n reversed List : ");
		while(it.hasPrevious()) {
			System.out.printf(" %s ", it.previous());
		}
		
	}
	
	public static void main(String[] args) {
		new LinkedListEx();
	}
}
