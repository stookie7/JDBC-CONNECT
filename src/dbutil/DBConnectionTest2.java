package dbutil;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnectionTest2 {

    public static void main(String[] args) {
        // DB Connection 작업을 직접 해보세요.
        // 1. Connection 객체 선언
        Connection conn = null;

        // 2. DB Connection Test
        // 1) 드라이버 로드(ClassNotFoundException)
        // 2) Connection 객체 생성(SQLException)
        // 객체 생성시 정보
        // url, user, password
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("드라이버 로드 성공");
            String url = "jdbc:mysql://localhost:3306/jdbc";
            String user = "jdbcuser";
            String password = "jdbcuser";
            
            conn = DriverManager.getConnection(url, user, password);
            
            System.out.println(conn);
            System.out.println("데이터베이스 접속 성공");
        
        } catch (ClassNotFoundException e) {
            System.out.println("드라이버 로드 실패");
        } catch (SQLException sqle) {
            System.out.println("SQL 연결 실패");
        } finally {
            try {
                if (conn !=null)
                    conn.close();
            } catch (Exception e) {
                
            }
        }    
    }
}
