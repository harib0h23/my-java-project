package com.Mscore;
import java.util.*;
public class ScoreImpl implements Score {  // Score인터페이스를 구현함
	
	// HashMap : 키값으로 정렬되지 않음
	//private Map<String, ScoreVO> map = new HashMap<>();	
	// TreeMap : 키값으로 정렬
	private Map<String, ScoreVO> map = new TreeMap<>();	
	private Scanner sc = new Scanner(System.in);
	
	@Override
	public void insert() {
		// TODO Auto-generated method stub
		System.out.println("\n 자료 추가 ........");
		
		String hak;
		System.out.print("학번 : ");
		hak = sc.next();
		
		if(map.containsKey(hak)) {  // 입력한 학번이 이미 존재하는 경우
			System.out.println("이미 등록된 학번입니다.\n");
			return;
		}
		
		ScoreVO vo = new ScoreVO();
		vo.setHak(hak); // 입력한 학번을 vo클래스에 저장함
		System.out.print("이름 : ");
		vo.setName(sc.next()); // 입력받은 네임을 vo클래스에 저장
		
		System.out.print("생년월일 : ");
		vo.setBir(sc.next());
		
		System.out.print("국어 점수 : ");
		vo.setKor(sc.nextInt());
		System.out.print("영어 점수 : ");
		vo.setEng(sc.nextInt());
		System.out.print("수학 점수 : ");
		vo.setMat(sc.nextInt());
		
		map.put(hak, vo);
		
		System.out.println("데이터 입력 완료 ........ \n");
		
	}

	@Override
	public void update() {
		//아까와 반대, 데이터가 있어야 수정 가능함.
		System.out.println("\n 자료 수정 ........");
		String hak; 
		System.out.println("수정할 학번 입력 : ");
		hak = sc.next();
		
		if(!map.containsKey(hak)) {
			System.out.println("등록된 학번이 없습니다.");
		return;
		}
		
		ScoreVO vo = map.get(hak);
		
		System.out.print("이름 : ");
		vo.setName(sc.next()); // 입력받은 네임을 vo클래스에 저장
		
		System.out.print("생년월일 : ");
		vo.setBir(sc.next());
		
		System.out.print("국어 점수 : ");
		vo.setKor(sc.nextInt());
		System.out.print("영어 점수 : ");
		vo.setEng(sc.nextInt());
		System.out.print("수학 점수 : ");
		vo.setMat(sc.nextInt());
		
		System.out.println("데이터가 수정되었습니다.\n");

	}

	@Override
	public void delete() {
		// TODO Auto-generated method stub
		System.out.println("\n 자료 수정 ........");
		String hak; 
		System.out.println("삭제할 학번 입력 : ");
		hak = sc.next();
		
		if(!map.containsKey(hak)) {
			System.out.println("등록된 학번이 없습니다.");
		return;
		}
		
		map.remove(hak);
		System.out.println("데이터가 삭제되었습니다.\n");

	}

	@Override
	public void listAll() {
		
		System.out.println("\n 전체 출력 ........");
		//list에 있는 값 꺼내오기
		Iterator<String> it = map.keySet().iterator();
		
		while(it.hasNext()) {
			String hak = it.next();
			ScoreVO vo = map.get(hak);
			System.out.println(vo);
		}
		System.out.println();
	}

	@Override
	public void searchHak() {
		
		System.out.println("\n 학번 검색 ........");
		String hak;
		System.out.println("검색할 학번 입력 : ");
		hak = sc.next();
		
		if(!map.containsKey(hak)) {
			System.out.println("등록된 학번이 없습니다.");
		return;
		}
		
		ScoreVO vo = map.get(hak);
		System.out.println(vo);
	}

	@Override
	public void searchNaime() {
		System.out.println("\n 이름 검색 ........");
		String name;
		System.out.println("검색할 이름 입력 : ");
		name = sc.next();

		Iterator<String> it = map.keySet().iterator();
		while (it.hasNext()) {
			String hak = it.next();
			ScoreVO vo = map.get(hak);
			if (vo.getName().startsWith(name)) { // 전체동일하지않고 첫글자만 쳐도 나온다
				System.out.println(vo);
			}
			System.out.println(vo);
		}
		System.out.println();
	}

}
