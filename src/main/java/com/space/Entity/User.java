package com.space.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "users")   // user는 SQL 예약어라서 users로 변경
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; //기본키

    @Column(nullable = false, unique = true) //null 불가능, 중복 불가능(unique=true) → 아이디 중복 체크 기능을 위해 필요
    private String username;

    private String password; //비밀번호

    private String name; //사용자 이름

    private String birthYear; //생년월일(연/월/일을 분리 저장)
    private String birthMonth;
    private String birthDay;

    private String phone; //전화번호
    private String email; //이메일
}
