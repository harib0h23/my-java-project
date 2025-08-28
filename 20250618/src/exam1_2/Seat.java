package exam1_2;

public class Seat {
	private boolean isOccupied = false;
	private SeatType SeatType;
	private String name = "";
	private int SeatNumber;
	
	Seat(int seatNumber)
	{
		this.SeatNumber = seatNumber;
	}
	
	public String getName()
	{
		return this.name;
	}
	
	
	/*public void setSeatNumber(int seatNumber)
	{
		this.SeatNumber = seatNumber;
	}*/
	
	public void reserve(SeatType SeatType, String name) {
		
		this.SeatType =SeatType;
		this.name = name;
		this.isOccupied = true;
	}
	
	public void cancel(String name)
	{
		this.SeatType = null;
		this.name = null;
		this.isOccupied =false;
	}
	public boolean isOccupied()
	{
		return this.isOccupied;
	}
	
	public boolean match(String name)
	{
		return this.name.equals(name);
	}
	
}
