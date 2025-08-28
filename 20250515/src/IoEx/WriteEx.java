package IoEx;

public class WriteEx {

	public static void main(String[] args) {
	// write() 메소드 : 화면 출력시 버퍼에 저장만 된다.
	// System.out.flush(); 메소드를 실행해줘야 출력됨. 버퍼에 저장되어 있는 내용을 비우라는 뜻.
		System.out.write(65); //65는 아스키코드 (='A')
		System.out.flush();  //이걸 써줘야 write가 출력이 됨
		System.out.println();
		byte[] by = {'J','A','V','A'};
		System.out.write(by, 0, 4); //by는 byte를 의미 / 0, 4는 첫번째 0부터 4개까지 라는 의미
					//바이트 배열의 사용한 경우는 autoflush 기능이 내장되어 있다.
		
		
	}

}
