package Com.ioex;
/*
 * 문자 하나를 입력받아 그 문자가 산술연산자인지 아닌지를 판단하는 프로그램을 만들어라
 * '+', '-', '*', '/', '%'
 * 삼항연산자 사용
 */
import java.io.*;

public class Exam250520_02 {

	public static void main(String[] args) throws IOException{
	
			
		
		
		 char yon;
		 boolean bool = false;
		 
		 System.out.print("산술연산자 입력(+, -, *, /, %) :");
		 yon = (char)System.in.read();
		
		 //bool = yon =='+' || yon =='-'|| yon =='*'|| yon =='/'|| yon =='%'? true : false;
		//	System.out.println(yon+"는 산술연산자"+(bool ? "입":"가 아닙")+"니다.");

		
		if(yon =='+' || yon =='-'|| yon =='*'|| yon =='/'|| yon =='%')
			 bool = true;  //참일때만 실행됨.
		else
			 bool = false;
		
		System.out.println(yon+"는 산술연산자"+(bool ? "입":"가 아닙")+"니다.");
	}

}
