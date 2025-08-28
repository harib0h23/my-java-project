package com.objectex;

//실행의 주체가 될 수는 없음. 메인 메소드에서 가능함.

public class Tv {
	// 속성, 멤버 변수, 필드

	// 클래스 구성요소 중 필드(상태) 영역(공간은 아직 없음)
	public String color;        // 색상  
	public boolean power;   // 전원(on/off)
	public int channel;        // 채널
	
	//클래스가 분리되어있는 상태에서는 private는 접근이 안됨.

	// 우클릭 - source - generate getter
	public void setColor(String color) {
		this.color = color;
	}
	public void setPower(boolean power) {
		this.power = power;
	}
	public void setChannel(int channel) {
		this.channel = channel;
	}
	
	
	public String getColor() {
		return color;
	}
	public boolean isPower() {
		return power;
	}
	public int getChannel() {
		return channel;
	}
	
	// 클래스 구성요소 중 메소드(함수,행위와 동작) 영역
	public void power() {power = !power;};
	public void channelUp() {channel++;}
	public void channelDown() {channel--;}
	
	//public은 어디서든 접근 가능

}
