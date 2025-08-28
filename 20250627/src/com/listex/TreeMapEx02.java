package com.listex;

import java.util.*;

class Sung {
	private String name;
	private int kor, eng, mat, tot;

	public Sung() {
		// TODO Auto-generated constructor stub
	}

	public Sung(String name, int kor, int eng, int mat) {
		this.name = name;
		this.kor = kor;
		this.eng = eng;
		this.mat= mat;
		this.tot = kor+eng+mat;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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
		return tot;
	}

}

public class TreeMapEx02 {

	public static void main(String[] args) {
		TreeMap<String, Sung> map = new TreeMap<String, Sung>();
		
		map.put("3333", new Sung("김말자", 80,80,70));
		map.put("2222", new Sung("이순신", 100,100,100));
		map.put("1111", new Sung("후후후", 90,80,80));
		map.put("4444", new Sung("히히히", 90,90,90));
		map.put("5555", new Sung("하하하", 70,80,70));
		
		// System.out.println(map);
		
		String key;
		Set<String> set = map.keySet();
		Iterator<String> it = set.iterator();
		
		while(it.hasNext()){
			key = it.next();
			Sung data = map.get(key);
			System.out.printf("%7s %10s %5d %5d %5d %5d %n",
			key, data.getName(), data.getKor(), data.getEng(), data.getMat(), data.getTot());
		}
		
		
		
		
		
		
	}
}
