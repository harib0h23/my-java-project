package dowhileex;

/*
 *  문]
 *      숫자  1부터 계속 더해나가서 몇 까지 더 하면 합이 100을 넘는지를 알아보는 
 *      프로그램을 구현하시오.
 */

public class breakEx {
	public static void main(String[] args) {
		
		int sum = 0;
		int i= 0;
		
		while(true) {       //(break할)조건이 많을 때 많이 쓰는 형태
			if(sum > 100)
				break;
			
			i++;
			sum += i;
		}
		System.out.println("i="+i+",sum"+sum);
		
		
	}

}
