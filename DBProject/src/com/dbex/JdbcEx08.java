package com.dbex;

import java.sql.*;
public class JdbcEx08 {
	
	public static void main(String[] args) {
		
		/*  transaction : 논리적인 작업 단위를 의미함
		 *     - insert, delete, update 등의 작업들을 하나의 논리적인 작업단위로 묶어서
		 *       쿼리 실행시 모든 작업이 정상적으로 처리된 경우에는 commit을 실행해서
		 *       db에 반영하고, 쿼리실행시 하나라도 정상처리되지 않은 경우,
		 *       rollback을 실행해서 작업단위 내 모든 작업을 취소함. 
		 */
		// 데이터 추가 - 바인딩
		String sql1 = "insert into department values(?,?,?,?)";
		
		// 데이터 수정
		String sql2 = "update department set dname=?, loc=? where deptno=?";
		
		Connection con = null;
		PreparedStatement pstmt = null;
		
		try {
			////////////////  transaction 시작 ////////////////
			// 하나의 논리적인 작업 단위가 시작됨
			con = ConnUtil.getConnetion();
			// autoCommit 기능을 비활성화 시킴
			con.setAutoCommit(false);
			// ----------- sql1번 작업 시작
			pstmt = con.prepareStatement(sql1);  // 첫번째 쿼리문 실행
			pstmt.setInt(1, 255);
			pstmt.setString(2, "핵물리학과");
			pstmt.setInt(3, 200);
			pstmt.setString(4, "9호관");  // 입력후 무조건 실행해야함
			pstmt.executeUpdate();  // insert
			// ----------- sql1번 작업 끝
			
			// ----------- sql2번 작업 시작
			pstmt = con.prepareStatement(sql2);  // 첫번째 쿼리문 실행
			pstmt.setString(1, "생명공학과");
			pstmt.setString(2, "8호관");  // 입력후 무조건 실행해야함
			pstmt.setInt(3, 255);
			pstmt.executeUpdate();  // insert
			// ----------- sql2번 작업 끝
			// 쿼리가 정상적으로 실행된 경우에는 데이터베이스에 반영이 됨
			con.commit();
			System.out.println("데이터베이스에 성공적으로 반영됩니다.");
		} catch (SQLException s1) {
			try {
				con.rollback();
				System.out.println("데이터베이스에 반영이 취소됩니다.");
			} catch (SQLException s2) {
				s2.printStackTrace();
			}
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
