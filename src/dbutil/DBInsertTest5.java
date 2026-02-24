package dbutil;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import domain.PersonRe;


public class DBInsertTest5 {

    public static void main(String[] args) {
        // DB연결을 위한 값을 생성
        String url = "jdbc:mysql://localhost:3306/jdbc";
        String user = "jdbcuser";
        String password = "jdbcuser";

        // Record객체의 역할은 값을 변경없이 전달, 받는 역할
        PersonRe vo = new PersonRe().builder()
        .userId("testuser10").userPw("testuserPw").userName("testuser")
        .userEmail("testuser@test.com").phone1("032").phone2("9392-2334")
        .age((byte)34).address1("어딘가..").address2("알수없는 곳")
        .regDate(null).modifyDate(null).build();
        
        
        // DB 작업(PreparedStatment)
        // 1. Connection 객체 생성
        try (Connection conn = DriverManager.getConnection(url, user, password)){
            // 2. SQL 작성(PreparedStatement에 사용할)
            String sql = "insert into person (userId, userPw, userName, userEmail, phone1, phone2, age, address1, address2) values (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            // 3. PreparedStatement 객체 생성
            PreparedStatement pstmt = conn.prepareStatement(sql);
            // 4. SQL에 ?에 대한 데이터를 추가
            pstmt.setString(1, vo.userId());
            pstmt.setString(2, vo.userPw());
            pstmt.setString(3, vo.userName());
            pstmt.setString(4, vo.userEmail());
            pstmt.setString(5, vo.phone1());
            pstmt.setString(6, vo.phone2());
            pstmt.setByte(7, vo.age());
            pstmt.setString(8, vo.address1());
            pstmt.setString(9, vo.address2());
            // PreparedStatement 사용 장점 :) 편의성, 2) 보안성(값 검증 처리)
            System.out.println(pstmt);

            // 5. SQL 실행 - 메서드에 매개변수 없어요.
            int result = pstmt.executeUpdate();
            if (result != 0) {
                System.out.println("레코드 추가 성공");
            } else {
                System.out.println("레코드 추가 실패");
            }
        } catch (Exception e) {
            System.out.println("DB 작업 실패!");
            System.out.println(e.getMessage());
        }

    }
}
