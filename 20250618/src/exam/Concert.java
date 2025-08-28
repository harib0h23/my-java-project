package exam;
import java.util.Scanner;
/*그룹 객체배열
예약, 검색, 취소, 종료 기능 구현
reserve(), search(), cancel(), finish()
run() 실행기능*/
import java.util.*;
public class Concert {

	Scanner sc;
	Group group[] = new Group[3];

	public void run() {
		sc = new Scanner(System.in);
		System.out.println("글로벌 인 콘서트 예약프로그램");
		for (int i = 0; i < group.length; i++) {
			group[i] = new Group();  // 좌석등급별 배열 생성
		}
		while (true) {

			System.out.print("예약:1 조회:2 취소:3 종료:4 =>");
			int a = sc.nextInt();

			switch (a) {
			case 1:
				System.out.print("좌석구분 S(1) A(2) B(3) : ");
				int b = sc.nextInt();
				char ch = 0;
				String arr[] = group[b - 1].research();
				if (b == 1) {
					ch = 'S';
				} else if (b == 2) {
					ch = 'A';
				} else if (b == 3) {
					ch = 'B';
				}
				System.out.print((char) ch + " : ");
				for (int i = 0; i < arr.length; i++) {
					System.out.print(arr[i] + "\t");
				}
				System.out.println("현재 " + ch + "석 상태");
				for (int i = 1; i < 11; i++) {
					System.out.print("\t"+i+ "  ");
				}
				System.out.println();
				System.out.print("이름 : ");
				String name = sc.next();
				System.out.print("번호 : ");
				int c = sc.nextInt();
				group[b - 1].reserve(c, name);
				break;
			case 2:
				
				ch = 0;
				String arr1[][] = new String[3][10];
				for(int i=0;i<arr1.length;i++) {
						arr1[i] = group[i].research();					
				}
				for(int i=0;i<arr1.length;i++) {
					if (i == 0) {
						ch = 'S';
					} else if (i == 1) {
						ch = 'A';
					} else if (i == 2) {
						ch = 'B';
					}
					System.out.print((char)ch+" : ");
					for(int j=0;j<arr1[i].length;j++) {
						
						System.out.print(arr1[i][j]+" ");
					}
					System.out.println("\n");
					
				}
				
				break;
			case 3:
				System.out.print("좌석구분 S(1) A(2) B(3) : ");
				int d = sc.nextInt();
				char ch1 = 0;
				String arr2[] = group[d - 1].research();
				if (d == 1) {
					ch1 = 'S';
				} else if (d == 2) {
					ch1 = 'A';
				} else if (d == 3) {
					ch1 = 'B';
				}
				System.out.print((char) ch1 + " : ");
				for (int i = 0; i < arr2.length; i++) {
					System.out.print(arr2[i] + "\t");
				}
				System.out.println();
				System.out.print("이름 : ");
				String a1 = sc.next();
				group[d-1].cancle(a1);
				break;
			case 4:
				System.out.println("프로그램을 종료합니다");
				System.exit(0);
				break;
			default:
				break;
			}
		}
	}

}
