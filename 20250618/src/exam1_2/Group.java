package exam1_2;

public class Group {
	
	private Seat[] seat = new Seat[10];
	private SeatType seatType;
	
	Group(SeatType seatType)
	{
		for(int i = 0; i < 10; i++)
		{
			seat[i] = new Seat(i + 1);
		}
		this.seatType = seatType;
	}
	
	public void reserve(String name, int SeatNumber)
	{
		if(seat[SeatNumber].isOccupied())
		{
			System.out.print("이미 예약된 좌석 입니다.");
		}else {
			seat[SeatNumber].reserve(seatType, name);
		}
		
	}
	
	public void cancel(String name)
	{
		for(int i = 0; i < 10; i++)
		{
			if(seat[i].match(name))
			{
				seat[i].cancel(name);
			}
		}
	}
	
	public void printForReserve()
	{
		System.out.print(seatType.toString() + ":");
		for(int i = 0; i < 10; i++)
		{
			System.out.print( seat[i].isOccupied() ? seat[i].getName() : "--- " );
			//System.out.print();
		}
		System.out.println();
	}
	
	public void printForCheck()
	{
		System.out.print(seatType.toString() + ":");
		for(int i = 0; i < 10; i++)
		{
			System.out.print( seat[i].isOccupied() ? seat[i].getName() : "--- " + " ");
			System.out.print(" "+ (i + 1) + " ");
			//System.out.println();
		}
		System.out.println();
	}

}
