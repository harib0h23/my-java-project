package com.listex;
import java.util.*;
public class HastSetEx02 {

	public static void main(String[] args) {
		
		HashSet setA = new HashSet();
		HashSet setB = new HashSet();
		HashSet setHab = new HashSet();
		HashSet setKyo = new HashSet();
		HashSet setCha = new HashSet();
		
		setA.add("1");setA.add("2");setA.add("3");
		setA.add("4");setA.add("5");
		System.out.println("A : "+setA); //A : [1, 2, 3, 4, 5]
		
		setB.add("4");setB.add("5");setB.add("6");
		setB.add("7");setB.add("8");
		System.out.println("B : "+setB); //B : [4, 5, 6, 7, 8]
		
		//System.out.println(setA.addAll(setB));
		
		Iterator<String> it = setA.iterator();
		while(it.hasNext()) {
			setHab.add(it.next());
		}
		it = setB.iterator();
		while(it.hasNext()) {
			setHab.add(it.next());
		}		
		System.out.println("합집합 "+setHab); //[1, 2, 3, 4, 5, 6, 7, 8]

		it = setB.iterator();
		while(it.hasNext()) {
			Object tmp = it.next();
			if(setA.contains(tmp)) {
				setKyo.add(tmp);
			}
		}		
		System.out.println("교집합 "+setKyo);
		
		it = setA.iterator();
		while(it.hasNext()) {
			Object tmp = it.next();
			if(!setB.contains(tmp))
				setCha.add(tmp);
		}
		System.out.println("차집합 "+setCha);
		
		
	}
}
