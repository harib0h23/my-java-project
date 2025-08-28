package com.dbex;

import java.sql.*;

public class JdbcEx06 {
	
	public static void main(String[] args) {
		
		Connection con = null;
		PreparedStatement pstmt = null;
		
		try {
			con = ConnUtil.getConnetion();
			//PrepareStatement 객체 얻기
			String sql = "update professor set sal=? where name=?";
			pstmt = con.prepareStatement(sql);
			//바인딩 파라미터 세팅
			//쿼리의 ?(바인딩변수)에 대체될 실제값을 지정함
			pstmt.setInt(1, 500);
			pstmt.setString(2, "홍길동");
			
			//쿼리문 실행
			int i = pstmt.executeUpdate();
			System.out.println(i+"개의 행이 변경되었습니다.");
			
		} catch (SQLException se) {
			se.printStackTrace();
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
