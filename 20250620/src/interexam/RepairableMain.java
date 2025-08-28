package interexam;

public class RepairableMain {
	public static void main(String[] args) {
		
		Tank tank = new Tank();
		
		Dropship dropship = new Dropship();
		
		Marine marine = new Marine();
		
		SCV scv = new SCV();
		
		scv.repair(tank);  // scv가  tank를 수리하도록 한다.
		scv.repair(dropship);  
		//scv.repair(marine);  불가 인터페이스 구현된 클래스만 가능
		
	}
}
