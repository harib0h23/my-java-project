package com.listex;
import java.util.*;
public class IteratorEx {
	public static void main(String[] args) {
		
		ArrayList<String> list = new ArrayList<String>();
		list.add("1");
		list.add("2");
		list.add("3");
		list.add("4");
		list.add("5");
		
		System.out.println(list); // [1, 2, 3, 4, 5]
		ListIterator<String> it = list.listIterator();
		//Iterator<String> it = list.iterator();
		while(it.hasNext()) {
			System.out.print(it.next()+"   "); // 1   2   3   4   5   
		}
		System.out.println();
		while(it.hasPrevious()) {
			System.out.print(it.previous()+"   "); // 5   4   3   2   1
		}
	
	
	}

}
