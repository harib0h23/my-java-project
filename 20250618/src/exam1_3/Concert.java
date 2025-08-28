package exam1_3;

import java.util.*;
public class Concert {
	
	
	
	public void run() {
		Scanner sc = new Scanner(System.in);
		System.out.println("글로벌 인 콘서트 예약프로그램");
		while (true) {
			System.out.print("예약:1, 조회:2, 취소:3, 종료:4  => ");
			int menu = sc.nextInt();
			switch (menu) {
			case 1:  //예약
				//reserve();
				break;
			case 2:   //조회
				// search();
				break;
			case 3:  //최소
				//cancel();
				break;
			default:   //종료
				// finish()   System.out.println("종료합니다.");
			}
			System.out.println();
		}
	}
}
