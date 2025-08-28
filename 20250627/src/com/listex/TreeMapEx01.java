package com.listex;
import java.util.*;

/*
 *   TreeMap
 *   정렬된 상태로 데이터가 추가된다.
 *   sortedMap<K, V> subMap(K fromKey, k toKey) 메소트
 *   맵의 fromKey(키를 포함하고) ~toKey(키를 호팜하지 않음)의 범위를 가지는 부분을 값을 리던한다.
 */

public class TreeMapEx01 {

	public static void main(String[] args) {
		
		TreeMap<String, String> map = new TreeMap<>();
		map.put("만화", "마녀배달부 키키");
		map.put("호러", "스크림");
		map.put("영화", "황혼에서 새벽까지");
		map.put("방화", "쉬리");
		map.put("TV", "X-Files");  //자동정렬
		
		System.out.println(map); //  {TV=X-Files, 만화=마녀배달부 키키, 방화=쉬리, 영화=황혼에서 새벽까지, 호러=스크림}
		System.out.println();
		Map<String, String> subMap = map.subMap("방화", "호러");
		System.out.println(subMap);   // {방화=쉬리, 영화=황혼에서 새벽까지}
		
		
		
		
	}
}
