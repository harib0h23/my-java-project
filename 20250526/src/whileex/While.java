package whileex;

/*
 *  문]
 *      반복 횟수를 알지 못할 경우 while문을 이용함
 *  
 *      -1이 입력될 때까지 정수를 계속 입력받아 합계를 구하고,
 *      평균을 구하여 출력하는 프로그램을 구현하시오.
 *      
 *      변수)
 *      1 => 정수를 입력받을 변수 n
 *      2 => 합계를 저장할 변수 sum
 *      3 => 입력된 정수값에 개수를 저장할 변수 cnt
 *      4 => 합계를 이용하여 평균을 구해서 저장할 변수 avg (double)
 *      
 */
import java.util.*;
public class While {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int n, cnt = 0, sum = 0;
		double avg = 0;
		
		System.out.print("정수 입력(마지막에 -1을 입력) : ");
		n = sc.nextInt();
				
		//마지막값을 모를 때 while문을 씀(for는 앞뒤가 분명할 때 사용)
		while (n != -1) { // 조건 : -1이 아니면 참(수행함) 
			sum += n;
			cnt++;
			System.out.print("정수 입력(마지막에 -1을 입력) : ");
			n = sc.nextInt();
			//System.out.println(sum);
			//System.out.println(cnt);
		}
		avg = sum / cnt;
		System.out.println("합계 :"+sum+"평균"+avg);
		
		
		
		

	}

}
