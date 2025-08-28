package dowhileex;

/*
 *  문]문2]
      콜라, 사이다, 마운틴, 초코송이, 에이스, 웨하스 메뉴를 선택하여 선택한 메뉴가 출력되는
      자판기프로그램을 작성하라.
     단, 0번을 누르면 프로그램 종료
      

   
출력결과
콜라-1, 사이다-2, 마운틴-3, 초코송이-4, 에이스-5, 웨하스-6(0 종료)3
마운틴
콜라-1, 사이다-2, 마운틴-3, 초코송이-4, 에이스-5, 웨하스-6(0 종료)4
초코송이
콜라-1, 사이다-2, 마운틴-3, 초코송이-4, 에이스-5, 웨하스-6(0 종료)2
사이다
콜라-1, 사이다-2, 마운틴-3, 초코송이-4, 에이스-5, 웨하스-6(0 종료)5
에이스
콜라-1, 사이다-2, 마운틴-3, 초코송이-4, 에이스-5, 웨하스-6(0 종료)0
선택하신 상품이 없습니다.



위의 두문제를   while과 do~while문으로 구현하시오.


 */
import java.util.*;
public class WhileEx03{
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int n = 1; //메뉴 선택
		String str=""; //메뉴(음료) -> 콜라, 사이다, 마운틴, 초코송이, 에이스, 웨하스

		
		for(;n != 0;n++){
			System.out.print("콜라-1, 사이다-2, 마운틴-3, 초코송이-4, 에이스-5, 웨하스-6(0 종료) : ");
			n = sc.nextInt();
			if(n==0) {
				System.out.println("프로그램을 종료합니다.");
				return;
			}
			switch(n) {
			//case 0:
			//	System.out.println("프로그램을 종료합니다.");
			//	break;
			case 1:
				str="콜라";
				System.out.println(str);
				break;
			case 2:
				str="사이다";
				System.out.println(str);
				break;
			case 3:
				str="마운틴";
				System.out.println(str);
				break;
			case 4:
				str="초코송이";
				System.out.println(str);;
			case 5:
				str="에이스";
				System.out.println(str);
				break;
			case 6:
				str="웨하스";
				System.out.println(str);
				break;
			default:
				System.out.println("선택하신 상품이 없습니다.");
				break;
			}
			
			
			
			
			
		}
		
		
		
		
/*		do{
			System.out.print("콜라-1, 사이다-2, 마운틴-3, 초코송이-4, 에이스-5, 웨하스-6(0 종료) : ");
			n = sc.nextInt();
			
			switch(n) {
			case 0:
				System.out.println("프로그램을 종료합니다.");
				break;
			case 1:
				str="콜라";
				System.out.println(str);
				break;
			case 2:
				str="사이다";
				System.out.println(str);
				break;
			case 3:
				str="마운틴";
				System.out.println(str);
				break;
			case 4:
				str="초코송이";
				System.out.println(str);;
			case 5:
				str="에이스";
				System.out.println(str);
				break;
			case 6:
				str="웨하스";
				System.out.println(str);
				break;
			default:
				System.out.println("선택하신 상품이 없습니다.");
				break;
			}
			
		}while(n != 0);
			
			
			
		*/
		
		
		
		
		
		
		
/*		while(n != 0){
			System.out.print("콜라-1, 사이다-2, 마운틴-3, 초코송이-4, 에이스-5, 웨하스-6(0 종료) : ");
			n = sc.nextInt();
			
			switch(n) {
			case 0:
				System.out.println("프로그램을 종료합니다.");
				break;
			case 1:
				str="콜라";
				System.out.println(str);
				break;
			case 2:
				str="사이다";
				System.out.println(str);
				break;
			case 3:
				str="마운틴";
				System.out.println(str);
				break;
			case 4:
				str="초코송이";
				System.out.println(str);;
			case 5:
				str="에이스";
				System.out.println(str);
				break;
			case 6:
				str="웨하스";
				System.out.println(str);
				break;
			default:
				System.out.println("선택하신 상품이 없습니다.");
				break;
			}
			
			
			
			
			
		}*/
		
		
		
		
	}

}
