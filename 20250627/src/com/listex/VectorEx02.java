package com.listex;

import java.util.*;

public class VectorEx02 {
	
	private static final String colors[] = 
		{"검정", "노랑", "초록", "파랑", "주황", "연두"};    // 배열	
	
	public static void main(String[] args) {
		
		//제네릭 활용
		Vector<String> v = new Vector<>();
		
		for(String str : colors) {
			v.add(str);
		}
		
		System.out.println(v);
		System.out.println("요소 개수 : "+v.size());
		System.out.println();
		System.out.println("첫 번째 요소 : "+v.firstElement());
		System.out.println("네 번째 요소 : "+v.get(3));
		System.out.println("마지막 요소 : "+v.lastElement());
		
		// 첫 번째 요소를 "하양"으로 바꾼다
		v.set(0, "하양");   // 기존의 값이 지워지고 새로운 값이 들어감. size는 그대로
		System.out.println("변경 후");
		System.out.println("첫 번째 요소 :"+v.firstElement());
		System.out.println("요소 개수 : "+v.size());
		
		// 첫 번째 요소에 "빨강"을 추가한다
		v.insertElementAt("빨강", 0);   // 공간이 늘어나고 요소가 추가가 된다
		System.out.println("첫 번째 요소 :"+v.firstElement());
		System.out.println("요소 개수 : "+v.size());
		
		// 전체 출력
		System.out.println("\n전체 출력 : ");
		for(String str : v) {
			System.out.print(str+" ");
		}
		System.out.println();
		System.out.println();
		
		
		// 검색
		String s = "노랑";
		if(v.contains(s)) {
			int i = v.indexOf(s)+1;
			System.out.println(s+"의 인덱스"+i);
		}
		
		// 삭제
		v.remove(0);
		v.remove("파랑");
		System.out.println("\n삭제 후 전체 출력 : ");
		for(String str : v) {
			System.out.print(str+" ");
		}
		System.out.println();		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		// 오름차순 정렬
		Collections.sort(v);
		System.out.println("\n오름차순 정렬 후 출력 : ");
		for(String str : v) {
			System.out.print(str+" ");
		}
		System.out.println();		
		
		// 검색 : 오름차순 정렬된 자료에서만 검색을 할 수 있다
		int index = Collections.binarySearch(v, "보라");  // v에서 "ㅇㅇ"의 인덱스를 찾는다		
		System.out.println("\n 보라 : "+index+"에 위치함"); // 검색하고자 하는 자료가 없을 경우, 음수(-)가 출력됨 - 자료가 없음을 의미.
		
		// 내림차순 정렬
		Collections.sort(v, Collections.reverseOrder());;
		System.out.println("\n내림차순 정렬 후 출력 : ");
		for(String str : v) {
			System.out.print(str+" ");
		}
		System.out.println();		
		
		// 내림차순 검색
		index = Collections.binarySearch(v, "파랑", Collections.reverseOrder());  // reverseOrder역순
		System.out.println("\n 파랑 : "+index+"에 위치함"); 		// 없으면 음수(-)가 나온다. 내림차순 정렬 먼저 해야함.
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
