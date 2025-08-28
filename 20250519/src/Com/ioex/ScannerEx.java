package Com.ioex;
import java.util.*;
public class ScannerEx {

	public static void main(String[] args) {

		int kor, eng, mat;
		
		//스캐너 객체 생성
		Scanner sc = new Scanner(System.in);
		
		System.out.print("국어 점수 :");
		kor = sc.nextInt();
	
		System.out.print("영어 점수 :");
		eng = sc.nextInt();

		System.out.print("수학 점수 :");
		mat = sc.nextInt();
		
		int sum = kor + eng + mat;
		float avg = sum /(float)3.0;
		
		System.out.println("총점 :"+sum);
		System.out.printf("평균 : %.2f%n", avg);
	}

}
