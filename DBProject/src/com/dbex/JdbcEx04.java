package com.dbex;

import java.sql.*;

public class JdbcEx04 {
	
	public static void main(String[] args) {
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;
		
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
			String sql = "select deptno, dname, college, loc from department";  // 데이터조회
			// 위 쿼리문 실행
			// 실행하고자하는 쿼리문이 select인 경우, 
			//쿼리실행 결과를 리턴받을 수 있는 executeQuery(sql);를 사용함
			rs = stmt.executeQuery(sql);  // 위 쿼리문 실행 후 저장할 곳
			/*  rs 객체로부터 데이터 추출함
			 *  rs의 next()메소드는 커서를 다음행으로 이동시켜 이동된 위치에 행이 존재하면 true,
			 *  존재하지 않으면 false를 반환함
			 *  rs.next()가 참인 동안, 즉 결과집합에 행이 존재하는 동안
			 *  계속 rs로부터 데이터를 추출함
			 */
			while(rs.next()) {
			/*
			 * 커서가 위치한 행의 각각 컬럼에서 값을 추출함
			 * getXXX(컬럼위치),getXXX(컬럼이름)을 이용해서 컬럼값을 추출함 	
			 */
				int i = rs.getInt(1); //getXXX(컬럼위치)
				String s1 = rs.getString(2); 
				int j = rs.getInt("college"); //getXXX(컬럼이름)
				String s2 = rs.getString("loc");
				System.out.println(i+"\t"+s1+"\t"+j+"\t"+s2);				
			}
			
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
