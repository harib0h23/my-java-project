package whileex;

public class WhileEx01_2{

	public static void main(String[] args) {

		int i = 11;
		
		while(i-- != 0) {
			System.out.println(i);		
			for(int j = 0 ; j < 2_000_000_000 ; j++) {
				;
			}
		}
		System.out.println("Game Over");
		

	}

}
