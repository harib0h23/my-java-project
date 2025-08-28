package com.dbex;

/*
 *   Properties를 활용하여 sql 정의
 *     - sql문을 별도의 properties 파일에 정의하고, Properties 클래스를 이용하여
 *       properties파일을 읽어서 활용한다.
 *       파일을 읽을 때 : getProperty(String key)   
 */
import java.io.*;
import java.util.*;
import java.sql.*;

public class JdbcEx09 {
	
	public static void main(String[] args) //throws IOException, SQLException
	{
		Connection con = null;
	    PreparedStatement pstmt = null;
	    
		try {
			Properties pro = new Properties();
			pro.load(new FileInputStream("src/department.properties"));			
			
			con = ConnUtil.getConnetion();
			
			//department.properties에 정의된 sql문을 가져와서
			//praparedStatement 문을 만듬
			pstmt = con.prepareStatement(pro.getProperty("department_insert"));
			// 파라미터 값 설정(바인딩변수)
			pstmt.setInt(1, 100);
			pstmt.setString(2, "산업공학과");
			pstmt.setInt(3, 200);
			pstmt.setString(4, "5호관");
			int i = pstmt.executeUpdate();
			System.out.println(i+"개의 행이 추가되었습니다.");			
		} catch (SQLException s1) {
			s1.printStackTrace();
		}catch (IOException s2) {
			s2.printStackTrace();
		}finally {
			try {
				if(pstmt != null) pstmt.close();
			} catch (SQLException e2) {
				e2.printStackTrace();
			}
			
			try {
				if(con != null) con.close();
			} catch (SQLException e2) {
				e2.printStackTrace();
			}
		}	
		
	}

}
