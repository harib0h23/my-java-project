package com.excp;
import java.lang.reflect.Executable;

class InstallException extends Exception{
	public InstallException(String msg) {
		// TODO Auto-generated constructor stub
		super(msg);
	}
}




class SpaceException extends Exception{
	public SpaceException(String msg) {
		super(msg);
	}
}

class MemoryException extends Exception{
	public MemoryException(String msg) {
		super(msg);
	}
}



public class ExceptionEx08 {
	
	public static void main(String[] args) {
		try {
			startInstall();
			copyFiles();
		} catch (SpaceException se) {
			System.out.println("에러 메시지 : "+se.getMessage());
			se.printStackTrace();
			System.out.println("공간을 확보한 후에 다시 설치하시길 바랍니다.");
		}catch (MemoryException me) {
			System.out.println("에러 메시지 : "+me.getMessage());
			me.printStackTrace();
			System.gc();  // Garbage Collection을 수행하여 메모리를 늘려준다.
			System.out.println("다시 설치하시길 바랍니다.");
		}finally {
			deleteTempFiles();
		}
	} // end main 
	
	static void Install() throws InstallException{
		try {
			startInstall();
			copyFiles();
		} catch (SpaceException se) {
			InstallException ie = new InstallException("설치중 예외 발생!!");
			ie.initCause(se);   // 예외의 원인을 SpaceException으로 등록하겠다.
			throw ie;
		} catch (MemoryException me) {
			InstallException ie = new InstallException("설치중 예외 발생!!");
			ie.initCause(me);   // 예외의 원인을 SpaceException으로 등록하겠다.
			throw ie;
		}finally {
			deleteTempFiles();
		}
	}
	
	static void startInstall() throws SpaceException, MemoryException { 
		if(!enoughSpace()) {  // 설치할 공간이 부족할 때
			throw new SpaceException("설치할 공간이 부족합니다.");
		}
		if(!enoughMemory()) {  // 메모리 공간이 없을 때
			throw new MemoryException("메모리 공간이 부족합니다.");
		}
	}		
	static void copyFiles() {
		
		
		
	}
	
	
	static void deleteTempFiles() {
		
		
		
	}

	static boolean enoughSpace() {
		// 설치하는 필요한 공간이 있는지를 확인하는 곳
		return false;
	}
	
	static boolean enoughMemory() {
		// 설치하는 필요한 메모리 공간이 있는지를 확인하는 곳
		return true;
	}
	
	
	
	
	
	
	
}
