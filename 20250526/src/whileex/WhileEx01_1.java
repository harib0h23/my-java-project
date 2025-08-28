package whileex;

/*
 *   I can do it 을 다섯 번 출력
 *   i의 값이 0이 아닌 동안 계속 출력
 *   5 4 3 2 1 0일때 빠져나옴 / 1씩 감소
 *   
 */

public class WhileEx01_1 {

	public static void main(String[] args) {

		int i = 11;
		
		while(i-- != 0) {
			try {
				Thread.sleep(1000);
			}catch(InterruptedException e) {
				
			}
			//i--;
			System.out.println(i);
			//i--;			
		}
		System.out.println("Game Over");
		
		
		
	}

}
