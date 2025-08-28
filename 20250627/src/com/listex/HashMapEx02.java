package com.listex;
import java.util.*;
public class HashMapEx02 {

	public static void main(String[] args) {
		
		HashMap<String, String> map = new HashMap<>();
		map.put("myId", "1234");
		map.put("asdf", "1111");
		map.put("asdf", "1234");
		
		//System.out.println(map); //{myId=1234, asdf=1234}
		
		Scanner sc = new Scanner(System.in);
		while(true) {
			System.out.println("ID와 PASSWORD를 입력해주세요.");
			System.err.print("ID : ");
			String id = sc.nextLine().trim();
			System.out.println("PASSWORE : ");
			String pw = sc.nextLine().trim();
			System.out.println();
			if(!map.containsKey(id)) {
				System.out.println("입력하신 ID는 존재하지 않습니다.");
				continue;
			}
			if(!(map.get(id).equals(pw))) {
				System.out.println("입력하신 PASSWORD가 일치하지 않습니다.");
			}else {
				System.out.println("ID와 PASSWORD가 일치합니다.");
				break;
			}
		}
		
		
	}
}
