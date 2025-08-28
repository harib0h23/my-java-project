package com.dbex;

/*  PreparedStatement 
 * 
 *    - SQL의 형태는 동일하나 조건이나 변수 값이 다른 문장을 바인딩변수를
 *      사용해서 변수처럼 처리함으로써 항상 동일한 SQL문을 동일하게 처리할 수 있다.
 *      
 *    PreparedStatement객체의 생성 및 바인딩 변수의 사용
 *    
 *     // 바인딩 변수는 실제값으로 대체될 부분에 사용됨
 *       String sql = insert into department values(?,?,?,?);
 *       PreparedStatement pstmt = con.prepareStatement(sql);
 *       
 *     // 바인딩 변수의 개수만큼 순서대로 해당 변수와 대체될 값을 지정해 줌
 *       pstmt.setInt(1, 203);
 *       pstmt.setString(2, "생명공학과");
 *       pstmt.setInt(3, 200);
 *       pstmt.setString(4, "6호관");  ...순서대로 감
 *       
 *        바인딩 변수는 컬럼명에는 절대 사용할 수 없다.
 */

import java.sql.*;
public class JdbcEx05 {

	public static void main(String[] args) {
		/*
		 * PreparedStatement 를 사용하는 경우
		 * 
		 *  sql 쿼리에서 실제값으로 대체될 부분을 ?로 처리한다.
		 *  ?는 데이터베이스에서 sql실행시에 실제 값으로 대체된다.
		 */
		
		String sql = "insert into professor values(?,?,?,?,?,sysdate,?,?)";
		
		Connection con = null;
		PreparedStatement pstmt = null;
		
		try {
			con = ConnUtil.getConnetion();
			//PrepareStatement 객체 얻기
			pstmt = con.prepareStatement(sql);
			//바인딩 파라미터 세팅
			//쿼리의 ?(바인딩변수)에 대체될 실제값을 지정함
			pstmt.setInt(1, 9920);
			pstmt.setString(2, "홍길동");
			pstmt.setString(3, "Gildong Hong");
			pstmt.setString(4, "전임교수");
			pstmt.setInt(5, 450);
			pstmt.setInt(6, 40);
			pstmt.setInt(7, 203);
			
			//쿼리문 실행
			int i = pstmt.executeUpdate();
			System.out.println(i+"개의 행이 추가되었습니다.");
		} catch (SQLException se) {
			se.printStackTrace();
		} finally {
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
