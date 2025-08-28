package Com.ioex;

import java.io.*;
/*
 * 숫자열(두 자리 이상 입력받기)
 * 
 * BufferedReader br = 
 *              new BufferedReader(new InputStreamReader(System.in));
 *              
 * String imsi = br.readLine();  --> 문자열로 입력
 *    --> 문자열을 숫자열로 바꾸어주는 메소드 
 *           ->  Integer.parseInt(imsi);
 *              Integer -> Wrapper 클래스
 *       
 *         숫자를 문자로 바꾸려면 -> string.valueOf(imsi);
 *         
 * 문자열을 숫자로 바꾸려면
 *    String str = br.readLine();
 *    byte b = Byte.parseByte(str);
 *    short s = Short.parseShort(str);
 *    int i = Integer.parseInt(str);
 *    long l = Long.parseLong(str);
 *    float f = Float.parseFloat(str);
 *    double d = Double.parseDouble(str);
 *         
 */

// 각 과목을 점수를 입력 받으시오.(국어, 영어, 수학) ...정수
public class InputEx05 {

	public static void main(String[] args) throws IOException{
		
		int kor, eng, mat;
		 //버퍼 생성
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in)); //*암기*
		
		System.out.print("국어 점수 :");
		kor = Integer.parseInt(br.readLine());  // *암기*
		 //문자열br.readLine() -> 정수로 변환한 후Integer.parseInt에 정수형 변수에 저장kor = 한다.
		System.out.print("영어 점수 :");
		eng = Integer.parseInt(br.readLine()); 		
		System.out.print("수학 점수 :");
		mat = Integer.parseInt(br.readLine()); 		
		
		int sum = kor + eng + mat;
		float avg = sum /(float)3.0;
		
		System.out.println("총점 :"+sum);
		System.out.printf("평균 : %.2f%n", avg); // %.2f --> 소수 두자리까지 표시
		float f;
		System.out.print("실수입력 :");
		f = Float.parseFloat(br.readLine());
		
	}

}
