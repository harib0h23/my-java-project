package interexam;

public class Dropship extends AirUnit implements Repairable {

	public Dropship() {  //125
		super(125);
		hitPoint = MAX_HP;
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Dropship";
	}
	
}
