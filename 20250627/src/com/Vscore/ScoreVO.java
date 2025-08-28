package com.Vscore;

public class ScoreVO {
	private String hak, name, bir;
	private int kor, eng, mat, tot;
	public String getHak() {
		return hak;
	}
	public void setHak(String hak) {
		this.hak = hak;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getBir() {
		return bir;
	}
	public void setBir(String bir) {
		this.bir = bir;
	}
	public int getKor() {
		return kor;
	}
	public void setKor(int kor) {
		this.kor = kor;
	}
	public int getEng() {
		return eng;
	}
	public void setEng(int eng) {
		this.eng = eng;
	}
	public int getMat() {
		return mat;
	}
	public void setMat(int mat) {
		this.mat = mat;
	}
	public int getTot() {
		tot = kor+eng+mat;
		return tot;
	}
	
	@Override
	public String toString() {
		String str = String.format("%7s%10s%7s%5d%5d%5d%5d%6.1f"
				,hak, name, bir, kor, eng, mat, getTot(), (float)getTot()/3);
		return str;
	}
	
	
}
