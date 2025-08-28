package exam1_3;

import java.util.Scanner;

public class Seat {
	
	private int seatNumber;
	private String name = "";
	private Scanner sc;
	
	public Seat( String name, int seatNumber) {
		this.seatNumber = seatNumber;
		this.name = name;   
		this.isOccupied = true;
	}
	
	
   public void reserve(String name) {   //예약은 한자리만 가능하고, 좌석타입, 예약자 이름, 좌석 번호를 순서대로 입력받아 예약한다.
	   this.name = name;
   }
   
	public String getName(){
		return this.name;
	}
   
   //: 예약, 취소 기능
   public void cancel() {
	   
   }
   
      //: 좌석이 예약되어 있는지를 판별
   boolean  isOccupied() {
	   return this.isOccupied;	   
   }

   
    //: 예약자가 있는지를 판별
   boolean  match() {
	   this.name.equals(name)
	   
	   
   }
}
