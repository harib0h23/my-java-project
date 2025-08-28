package Com.ioex;

import java.io.*;

// 문자 하나 이상 올 때를 문자열로 처리
/*
 * InputStreamReader is = new InputStreamReader(System.in);
 * BufferedReader br = new BufererredReader(is)
 *                     string name = br.readLine();
 * 
 */
public class InputEx04 {

	public static void main(String[] args) throws IOException{
		String name;
		String nai;
		String addr;
		String tel;
		
		//객체 생성
		//InputStreamReader is = new InputStreamReader(System.in);
		//BufferedReader br = new BufferedReader(is);
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	
	System.out.print("이름 입력 :");
	name=br.readLine();
	System.out.print("나이 입력 :");
	nai=br.readLine();	
	System.out.print("주소 입력 :");
	addr=br.readLine();
	System.out.print("전번 입력 :");
	tel=br.readLine();
	//출력처리
	
	
	System.out.println("나의 이름은 "+name+"이고,\n 나이는 "
	+nai+"세, 주소는 "+addr+"이며, 전번은 "+tel+"입니다.");
	
	
	}

}
