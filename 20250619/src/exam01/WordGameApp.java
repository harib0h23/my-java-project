package exam01;

import java.util.*;
public class WordGameApp {
	private String startWord = "아버지"; //첫 제시단어
	private Scanner sc;  //입력
	private Player[] ps; //참가자들
	
	public WordGameApp() {
		sc = new Scanner(System.in);
	}
	
	public void createPlayers() {
		
		System.out.print("참가자 수 입력 : ");
		int nPs = sc.nextInt();
		ps = new Player[nPs];
		
		for (int i = 0; i < nPs ; i++) {
			System.out.print("참가자 이름 :");
			String name = sc.next();
			ps[i] = new Player(name);
		}
		
	}
	
	
	public void run() {
		System.out.println("끝말잇기 게임프로그램");
		//참가자를 위한 Player[] 배열 생성
		createPlayers();
		//시작 단어
		String lastWord = startWord;
		System.out.println("시작 단어 : "+lastWord);
		
		int next = 0; //참가자의 순서를 증가시키는 변수
		
		while(true) {
			// 다음 참가자가 단어를 입력하도록 한다.
			String newWord = ps[next].getWordFromUser();
			
			// 다음 참가자의 성공여부 검사
			if(!ps[next].checkSuccess(lastWord, newWord)) { //실패시
				System.out.println(ps[next].getName()+"이 졌습니다.");
				break; //게임 종료
			}
			next++; // 다음 참가자
			next %= ps.length;
			lastWord = newWord;			
		}
		
	}

	public static void main(String[] args) {
		
		WordGameApp game = new WordGameApp();
		game.run();
	}

}
