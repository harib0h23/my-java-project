package com.dbex;

/*   JDBC를 이용한 데이터베이스 연결 방법
 * 
 *   1. import java.sql.*;
 *   
 *   2. Driver 검색
 *       오라클 : oracle.jdbc.driver.OracleDriver
 *       
 *   3. 데이터베이스 연결
 *       Connection con = DriverManger.getConnection(url, id, password);
 *       오라클 url -> jdbc:oracle:thin:@localhost:1521:orcl
 *               id -> scott
 *               password -> tiger
 *               
 *   4. Query문 작성  
 *       1) Statement Class(정적클래스)
 *            Statement stmt = con.createStatement();
 *       2) PreparedStatement(동적클래스)
 *            PreparedStatement pstmt = con.prepareStatement(query);
 *            
 *   5. 결과 저장
 *       (정적)
 *       ResultSet rs = stmt.executeQuery(query);   --> select
 *       ResultSet rs = stmt.executeUpdate(query);   --> insert, update, delete
 *       
 *       (동적)
 *       ResultSet rs = pstmt.executeQuery(query);   --> select
 *       ResultSet rs = pstmt.executeUpdate(query);   --> insert, update, delete
 *   
 *   6. 사용 후 반드시 close() 한다. (데이터베이스 연결해제)
 */

// insert 데이터 추가

import java.sql.*;
public class JdbcEx01 {
	
	public static void main(String[] args) {
		// insert 데이터 추가
		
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
			String sql = "insert into department "
					+ "values(203, '제어계측공학과', 200, '7호관')";
			// 위 쿼리문 실행
			int result = stmt.executeUpdate(sql);
			System.out.println(result+"개의 행이 추가되었습니다.");			
			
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
