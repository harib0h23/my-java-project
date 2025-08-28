package exam01;

import java.util.*;
public class WordApp {
	//public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("참가자 수 입력 : ");
		int n = sc.nextInt();
		Player[] p = new Player[n];

		for (int i = 0; i < n; i++) {
			System.out.print("참가자 이름 :");
			String name = sc.next();
			p[i] = new Player(name);

		}
		while (true) {
			String word = "아버지";
			System.out.println(word);
			for (int i = 0; i < n; i++) {
				System.out.print("단어 입력 : ");
				String getword = sc.next();
				p[i].getWordFromUser(getword);
				p[i].checkSuccess(word, getword);
			}

		}

	}

}
