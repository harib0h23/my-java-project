package com.Exam6;

public class Phone {
	
	private String name;
	private String tel;
	
	public Phone(String name, String tel) {     //생성자가 있으면 setter가 필요 없음
		this.name = name;
		this.tel = tel;
	}

	public String getName() {
		return name;
	}

	public String getTel() {
		return tel;
	}
	
	

}
