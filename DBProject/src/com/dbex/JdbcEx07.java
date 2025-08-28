package com.dbex;

import java.sql.*;
public class JdbcEx07 {

	public static void main(String[] args) {
		Connection con = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		
		try {    // 무조건 외워야 함!!
			// jdbc 드라이브 메모리에 로딩
			
			con = ConnUtil.getConnetion();
			System.out.println("오라클 데이터베이스 연결 성공 !~~");
			//Statement 객체 얻기
			String sql = "select a.name, a.profno, a.position, b.dname "
					+ "from professor a, department b "
					+ "where a.deptno=b.deptno and a.deptno=?";
			stmt = con.prepareStatement(sql);
			//바인딩처리 (바인딩변수설정)
			stmt.setInt(1, 203);
			//쿼리 실행 시켜서 결과 얻기
			rs = stmt.executeQuery();  
			//실행 결과 값 추출하기
			while(rs.next()) {
			/*
			 * 커서가 위치한 행의 각각 컬럼에서 값을 추출함
			 * getXXX(컬럼위치),getXXX(컬럼이름)을 이용해서 컬럼값을 추출함 	
			 */
				
				String s1 = rs.getString("name"); 
				int i = rs.getInt("profno"); //getXXX(컬럼이름)
				String s2 = rs.getString("position");
				String s3 = rs.getString("dname");
				System.out.println(s1+"\t\t"+i+"\t\t"+s2+"\t"+s3);				
			}
			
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
