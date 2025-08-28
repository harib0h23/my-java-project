package com.sungex;

// 인원수 입력, 성적 처리, 출력을 처리하는 기능

/*   속성값 : 인원수, Record배열(객체 배열)
 *   기능 : 인원수 입력, 이름/각 과목 점수 데이터 입력, 성적 처리, 결과출력을 처리하는 기능 
 */

import java.util.*;
public class Sung {
	
	//주요 변수 선언 (속성을 구성)
	int inwon;    //인원수
	Record[] re;    //Record (객체)배열
	
	
  // 기능 (메소드)
	// 1. 인원수 입력 (~100명)
	public void set() {
		Scanner sc = new Scanner(System.in);
		
		do {
			System.out.print("인원수 입력(1~100명) : ");
			inwon = sc.nextInt();					
		}while(inwon < 1 || inwon > 100);
		
		// Record클래스의 배열변수를 inwon만큼 생성한 것, 인스턴스를 생성한 것은 아님.
		re = new Record[inwon];  // 배열의 크기만 잡음, 데이터가 들어갈 공간은 없음.
		
	}
	
	
 // 2. 데이터 입력 및 성적계산 기능
	public void input() {
		
		Scanner sc = new Scanner(System.in);
		
		String[] title = {"국어 점수", "영어 점수", "수학 점수"};
		
		for(int i = 0 ; i < inwon ; i++) {
			//인스턴스 생성, 데이터가 들어갈 공간을 만들어줌
			re[i] = new Record();
			
			System.out.print(i+1+"번째 이름 : ");
			re[i].name = sc.next();
			
			//인원수 만큼 과목 점수를 받음
			for(int j = 0 ; j < title.length ; j++) {
				System.out.print(title[j]+" : ");
				re[i].score[j] = sc.nextInt();      // 과목별 점수
				re[i].sum += re[i].score[j];      // 입력받은 점수를 더해 총점을 구함						
			}System.out.println("총점 : "+re[i].sum);			
			//평균구하기
			re[i].avg = re[i].sum / 3.0;  // 총점을 과목 수 만큼 나눠서 평균을 구함			
			System.out.println("평균 : "+re[i].avg);
		}		
	}
	
 // 3. 석차 계산 기능
	public void ranking() {
		int i, j;
		// 모든 학생의 석차를 1로 초기화
		for(i = 0 ; i < inwon ; i++)
			re[i].rank = 1;  // 모든 학생의 석차를 1로 초기화
		
		//석차 계산
		for(i = 0 ; i < inwon-1 ; i++) {    // 배열이 0부터이기 때문에 1을 빼줌
			for(j = i+1 ; j < inwon ; j++) {
				if(re[i].avg > re[j].avg) {
					re[j].rank++;
				}else if(re[i].avg < re[j].avg) {
				re[i].rank++;
				}
			}
		}
		
	}
	
 // 4. 결과(석차 포함) 출력
	public void print() {
		ranking();
		for(int i = 0 ; i < inwon ; i++) {
			System.out.println(re[i].name+"의 총점 :"+re[i].sum+", 평균 : "+re[i].avg+", 석차 : "+re[i].rank);
		}
		
		
	}
	
}
