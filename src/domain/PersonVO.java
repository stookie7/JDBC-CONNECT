package domain;

import java.sql.Timestamp;

public class PersonVO {

    // 멤버 변수
    private long id;
    private String userId;
    private String userPw;
    private String userEmail;
    private String userName;
    private String phone1;
    private String phone2;
    private byte age;
    private String address1;
    private String address2;
    private Timestamp regDate;
    private Timestamp modifyDate;

    // 생성자
    public PersonVO() {
    }

    // 필드 생성자
    public PersonVO(long id, String userId, String userPw, String userEmail, String userName,
                    String phone1, String phone2, byte age, String address1, 
                    String address2, Timestamp regDate, Timestamp modifyDate) {
        this.id = id;
        this.userId = userId;
        this.userPw = userPw;
        this.userEmail = userEmail;
        this.phone1 = phone1;
        this.phone2 = phone2;
        this.age = age;
        this.address1 = address1;
        this.address2 = address2;
        this.regDate = regDate;
        this.modifyDate = modifyDate;
    }
    // 메서드(Getter, Setter)

    public long getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public String getUserPw() {
        return userPw;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public String getUserName() {
        return userName;
    }

    public String getPhone1() {
        return phone1;
    }

    public String getPhone2() {
        return phone2;
    }

    public byte getAge() {
        return age;
    }

    public String getAddress1() {
        return address1;
    }

    public String getAddress2() {
        return address2;
    }

    public Timestamp getRegDate() {
        return regDate;
    }

    public Timestamp getModifyDate() {
        return modifyDate;
    }

    //setter

    public void setId(long id) {
        this.id = id;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setUserPw(String userPw) {
        this.userPw = userPw;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setPhone1(String phone1) {
        this.phone1 = phone1;
    }

    public void setPhone2(String phone2) {
        this.phone2 = phone2;
    }

    public void setAge(byte age) {
        this.age = age;
    }

    public void setAddress1(String address1) {
        this.address1 = address1;
    }

    public void setAddress2(String address2) {
        this.address2 = address2;
    }

    public void setRegDate(Timestamp regDate) {
        this.regDate = regDate;
    }

    public void setModifyDate(Timestamp modifyDate) {
        this.modifyDate = modifyDate;
    }
    
    @Override
    public String toString() {
        return "PersonVO [id=" + id + ", userId=" + userId + ", userPw=" + userPw 
             + ", userEmail" + userEmail 
             + ", userName=" + userName + ", phone1=" + phone1 + ", phone2=" + phone2 
             + ", age=" + age + ", address1=" + address1 + ", address2=" + address2 
             + ", regDate=" + regDate + ", modifyDate=" + modifyDate + "]";
    
}

}
