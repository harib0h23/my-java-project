package com.excp;
import java.io.*;
public class ExceptionEx07 {

	public static void main(String[] args) {
		// String ff = "";
		try {
			File f = createFile(args[0]); // 파일명이 입력 안됐을 경우 args[0]
			System.out.println(f.getName() + "파일이 성공적으로 생성되었습니다.");
		} catch (Exception e) {
			System.out.println(e.getMessage() + " 다시 입력해 주세요.");
		}
	}

	static File createFile(String fileName) throws Exception {

		try {
			if (fileName == null || fileName.equals("")) {
				throw new Exception("파일 이름이 유효하지 않습니다.");
			}
		} catch (Exception e) {
			// fileName이 부적절한 경우, 파일 이름을 '제목없음.txt'로 한다.
			fileName = "제목없음.txt";
		} finally {
			File f = new File(fileName); // File클래스의 객체를 만듬
			createNew(f); // 생성된 객체를 이용해서 파일을 생성함
			return f; // 만들어진 파일을 반환함
		}
	}

	static void createNew(File f) {
		try {
			f.createNewFile(); // 파일을 생성함
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
