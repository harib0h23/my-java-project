package com.Exam3;

public class Song {
	
	String title;
	String artist;
	int year;
	String country;	
		
	public Song() {    // 기본생성자
		
	}
	
	Song(String title, String artist, int year,	String country){
		this.title = title;
		this.artist = artist;
		this.year = year;
		this.country = country;   //매개변수로 모든 필드를 초기화하는 생성자
	}	
	
	void show(){
		System.out.println(year+"년 "+country+" 국적의 "+artist+"가 부른 "+title);
	}	
		
	public static void main(String[] args) {
		
		Song dancingqueen = new Song("Dancing Queen", "ABBA", 1978, "스웨덴");
		dancingqueen.show();
		
	}
}
