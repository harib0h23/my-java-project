package Com.ioex;
import java.io.*;
public class InputEx02 {

	public static void main(String[] args) throws IOException {
		System.out.print("문자 입력 :");
		char ch = (char)System.in.read(); //아스키코드값 이라서 (char)를 써줌 -문자 하나만 받음
		System.out.println(ch);
		
	}

}
