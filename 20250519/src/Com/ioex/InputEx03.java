package Com.ioex;

import java.io.IOException;

public class InputEx03 {

	public static void main(String[] args) throws IOException{

		int num1, num2;
		System.out.print("첫번째 숫자: ");
		num1 = System.in.read()-'0';        //문자 0('0')을 빼거나 숫자 48(48)을 빼거나 ..  숫자 두개 방지
		//System.in.read();           // /r ... 아스키코드값 13    엔터값을 빼줌
		//System.in.read();           //  /n을 의미..          		
		System.in.skip(2);     //위 두줄을 대체
		System.out.print("두번째 숫자: ");
		num2 = System.in.read()-48;
		
		System.out.println(num1);
		System.out.println(num2);
		
		
	}
	

}
