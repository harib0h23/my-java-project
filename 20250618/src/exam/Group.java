package exam;

/*Group (등급을 나타내는 클래스 등급별로 좌석 지정)
등급의 좌석예약, 예약취소, 현재 등급의 좌석 출력기능구현
*/
public class Group {
	private String[] arr = new String[10];
	
	public Group() {
		
		for(int i=0;i<arr.length;i++) {
			arr[i] = "---";
			
		}
	}
	
	public void reserve(int b, String c) {	//좌석 번호, 이름
		if(arr[b-1].equals("---")) {
			arr[b-1] = c;
			return;
		}System.out.println("예약자가 있습니다");
		
	}
	
	public void cancle(String a) {
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i].equals(a)) {
				arr[i] = "---";
				System.out.println(a+"님 취소 하였습니다");
				return;
			}
		}
		System.out.println("예약자 명단에 없습니다");
		
	}
	
	public String[] research() {
		return arr;
	}
	
}
