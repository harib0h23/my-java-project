package exam1_2;

import java.util.*;
public class ConcertApp {
	private static Group[] group;

	public static void main(String[] args) {
		ConcertApp ca = new ConcertApp();
		group = new Group[3];
		group[0] = new Group(SeatType.S);
		group[1] = new Group(SeatType.A);
		group[2] = new Group(SeatType.B);
		ca.run();
	}
	
	private void run()
	{
		
		while(true)
		{
			System.out.println("글로벌 인 콘서트 예약 프로그램");
			System.out.println("예약:1, 조회:2, 취소:3, 종료:4  =>");
			Scanner sc = new Scanner(System.in);
			int op = sc.nextInt();
			if(op == 4)
			{
				System.exit(0);
			}
			
			 
			switch (op) {
			case 1:
				System.out.print("좌석 구분 S(1), A(2), B(3) => ");
				int sTmp = sc.nextInt();
				SeatType sType;
				group[sTmp - 1].printForReserve();
				
				System.out.print("이름 : ");
				String reserver = sc.next();
				System.out.print("번호 : ");
				int seatNumber = sc.nextInt();
				group[sTmp - 1].reserve(reserver, seatNumber);
				
				break;
			case 2:
				group[0].printForCheck();
				group[1].printForCheck();
				group[2].printForCheck();
				break;
			case 3:
				System.out.print("좌석 구분 S(1), A(2), B(3) => ");
				int sTypetmp = sc.nextInt();
				group[sTypetmp - 1].printForCheck();
				System.out.print("이름 : ");
				String cancelName = sc.next();
				group[sTypetmp - 1].cancel(cancelName);
				
				
			default:
				break;
			}
		}
	}
	
	/*
	 * switch (seatType) {
		case S:
			seatS[SeatNumber - 1].reserve(seatType, name);
			break;
		case A:
			seatA[SeatNumber - 1].reserve(seatType, name);
			break;
		case B:
			seatB[SeatNumber - 1].reserve(seatType, name);
			break;
		default:
			System.out.print("예약 오류");
			break;
		}
		
		for(int i = 0; i < 10; i++)
		{
			if(seatS[i].match(name))
			{
				seatS[i].cancel(name);
				break;
			}
			if(seatA[i].match(name))
			{
				seatA[i].cancel(name);
				break;
			}
			if(seatB[i].match(name))
			{
				seatB[i].cancel(name);
				break;
			}
		}
		
		System.out.println(">>>>>>>>>>  조회를 완료 하였습니다.    <<<<<<<<<<<<");
	 */
	


}
