package whileex;
// 문] while문을 이용한 구구단 출력
public class whileEx05 {
	public static void main(String[] args) {
		
		int i=2, j;
		
		while(i <= 9) {
			j = 1;                           // **초기값!! while문 바로 전에 초기화해야함**
			while(j <= 9) {
				System.out.printf("%d * %d = %d%n", i, j, i*j);
				j++;
			}i++;
			System.out.println();
		}
		
		
		
		
		
	
	}
}
