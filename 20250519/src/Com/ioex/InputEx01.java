package Com.ioex;
import java.io.*; //외부에서 현재 페이지로 들어옴
public class InputEx01 {

	public static void main(String[] args) throws IOException {
		// 예외 전가 : 실행할 때 실행 메소드가 알아서 처리하게끔 위임함
		//               throws -> 예외 전가  throws IOException
		//try {
			// 아스키코드값을 입력 받아서 처리함
			System.out.print("문자 입력 :");
			int i = System.in.read();
			System.out.println("ASCII 코드 값 :"+i);
		//} catch (IOException e) {
		//	e.printStackTrace();
		//}
		
		
	}

}
