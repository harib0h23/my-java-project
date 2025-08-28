package com.Ascore;
import java.util.*;
public class ScoreImpl implements Score {  // Score인터페이스를 구현함

	private List<ScoreVO> vlist = new ArrayList<>();
	private Scanner sc = new Scanner(System.in);
	
	@Override
	public void insert() {
		// TODO Auto-generated method stub
		System.out.println("\n 자료 추가 ........");
		
		String hak;
		System.out.print("학번 : ");
		hak = sc.next();
		
		ScoreVO temp = readScore(hak);   // 입력한 학번이 있는지 확인
		
		if(temp != null) {  // 입력한 학번이 이미 존재하는 경우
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
		
		vlist.add(vo);
		System.out.println("데이터 입력 완료 ........ \n");
		
	}

	@Override
	public void update() {
		//아까와 반대, 데이터가 있어야 수정 가능함.
		System.out.println("\n 자료 수정 ........");
		String hak; 
		System.out.println("수정할 학번 입력 : ");
		hak = sc.next();
		
		ScoreVO vo = readScore(hak);
		if(vo == null) {
			System.out.println("등록된 학번이 없습니다.");
		return;
		}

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
		
		ScoreVO vo = readScore(hak);
		if(vo == null) {
			System.out.println("등록된 학번이 없습니다.");
		return;
		}
		vlist.remove(vo);
		System.out.println("데이터가 삭제되었습니다.\n");

	}

	@Override
	public void listAll() {
		
		System.out.println("\n 전체 출력 ........");
		//list에 있는 값 꺼내오기
		Iterator<ScoreVO> it = vlist.iterator();
		
		while(it.hasNext()) {
			ScoreVO vo = it.next();
			// System.out.print(vo.getHak());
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
		
		ScoreVO vo = readScore(hak);
		
		if(vo != null) {
			//System.out.println(vo); // 아래 여덟줄과 동일
			System.out.print(vo.getHak()+"\t");
			System.out.print(vo.getName()+"\t");
			System.out.print(vo.getBir()+"\t");
			System.out.print(vo.getKor()+"\t");
			System.out.print(vo.getEng()+"\t");
			System.out.print(vo.getMat()+"\t");
			System.out.print(vo.getTot()+"\t");
			System.out.println(vo.getTot()/3);
		}
	}

	@Override
	public void searchNaime() {
		System.out.println("\n 이름 검색 ........");
		String name;
		System.out.println("검색할 이름 입력 : ");
		name = sc.next();
		
		for(ScoreVO vo : vlist) {
			if(vo.getName().startsWith(name)) {  // 전체동일하지않고 첫글자만 쳐도 나온다
				System.out.println(vo);				
			}
		}
		System.out.println();
	}
	
	public ScoreVO readScore(String hak) {
		ScoreVO vo = null;
		for(ScoreVO temp : vlist) {  // vector에 있는 자료를 넘겨줌
			if(temp.getHak().equals(hak)) { // 입력한 hak과 비교
				vo = temp;
				break;
			}			
		}
		return vo;  // 입력한 학번이 존재하는가를 리턴
	}

}
