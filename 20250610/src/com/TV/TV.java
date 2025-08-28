package com.TV;

public class TV {

		private String maker;
		private int yondo;
		private int size;         //캡슐화  변수를 바꾸지 못하게 함
		
		TV(String maker, int yondo, int size){
			this.maker = maker;
			this.yondo = yondo;
			this.size = size;
		}
		
		void show() {
			System.out.println(maker+"에서 만든 "+yondo+"년형 "+size+"인치 TV");
		}
		


}
