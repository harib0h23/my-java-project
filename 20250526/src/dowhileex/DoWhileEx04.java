package dowhileex;

/*
 *  a~z까지 출력
 */

public class DoWhileEx04 {
	public static void main(String[] args) {
		
		char ch='a';
		
		do {
			System.out.print(ch+" ");
			ch = (char)(ch+1);
		}while(ch <='z');
		
		
	}

}
