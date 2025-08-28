package rensyu;

public class ForRen05 {

	public static void main(String[] args) {

		int a, b, c;
		
		for( a = 1 ; a <=5 ; a++) {
			for( b = 5 ; b >= a ; b--) {
				System.out.print("  ");
			}
			for( c = 1 ; c <= a*2-1 ; c++) {
				System.out.print("*");
			}System.out.println();						
		}
	
		for(a = 1 ; a <=5 ; a++) {
			for(b = 0 ; b <= a ; b++) {
				System.out.print("  ");
			}
			for(c = 7 ; c >= a*2-1 ; c--) {
				System.out.print("*");
			}System.out.println();
		}
		
		
		//미완
		
		
		
		
	}

}
