package com.listex;
import java.util.*;
public class QueueEx01 {
	
	static Queue q = new LinkedList<>();  // Queue는 인터페이스라 구현체 필요
	static final int MAX_SIZE = 5;
	
	public static void main(String[] args) {
		
		System.out.println("help를 입력하면 도움말을 볼 수 있습니다.");
		
		while(true) {
			System.out.print(" >> ");
			try {
				Scanner sc = new Scanner(System.in);
				String input = sc.nextLine().trim();
				if("".equals(input)) continue;
				save(input);
				if(input.equalsIgnoreCase("q")) {
					System.out.println("프로그램을 종료합니다.");
					System.exit(0);
				} else if (input.equalsIgnoreCase("help")) {
					// 도움말 출력
					System.out.println("help - 도움말을 보여줍니다.");
					System.out.println("q 또는 Q - 프로그램을 종료합니다.");
					System.out.println("history - 최근에 입력한 명령어를 " + MAX_SIZE + "개 보여줍니다.");
				} else if (input.equalsIgnoreCase("history")) {
					int i = 0;
					LinkedList temp = (LinkedList) q;
					ListIterator it = temp.listIterator();
					while (it.hasNext()) {
						System.out.println(++i + ". " + it.next());
					}
				}else {
					System.out.println(input);
				}				
			} catch (Exception e) {
				// TODO: handle exception
				System.out.println("입력 오류입니다.");
			}
		}
	}
	
	public static void save(String input) {
		// 명령어가 있으면 큐에 저장
		if(!"".equals(input)) {
			q.offer(input);
		}
		// 큐에 최대 크기를 넘으면 처음 입력한 것을 삭제함
		if(q.size() > MAX_SIZE) {
			q.remove();
		}
	}

}
