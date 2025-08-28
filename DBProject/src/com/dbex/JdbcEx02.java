package com.dbex;

// update : 제어계측공학과 -> 컴퓨터공학과   로 변경

import java.sql.*;
public class JdbcEx02 {
	
	public static void main(String[] args) {
		Connection con = null;
		Statement stmt = null;
		
		try {    // 무조건 외워야 함!!
			// jdbc 드라이브 메모리에 로딩
			Class.forName("oracle.jdbc.driver.OracleDriver");
			//System.out.println("오라클 드라이브 로딩 성공 !~~");		
			//Connection 객체 얻기
			String url = "jdbc:oracle:thin:@localhost:1521:orcl";
			String id = "scott";
			String password = "tiger";
			con = DriverManager.getConnection(url, id, password);
			//System.out.println("오라클 데이터베이스 연결 성공 !~~");
			//Statement 객체 얻기
			stmt = con.createStatement();    //까지 무조건 외워야 함!!
			// sql 작성 --> 데이터 추가
			String sql = "update department set dname='컴퓨터공학과'"  // 띄어쓰기 중요
					+ " where deptno=203";
			// 위 쿼리문 실행
			int result = stmt.executeUpdate(sql);
			System.out.println(result+"개의 행이 수정되었습니다.");			
			
		} catch (ClassNotFoundException ce) {
			ce.printStackTrace();			
		}
		catch (SQLException se) {
			se.printStackTrace();			
		}
		finally {
			
			try {
				if(stmt != null) stmt.close();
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
