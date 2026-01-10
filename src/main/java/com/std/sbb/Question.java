package com.std.sbb;

//import jakarta.persistence.*;
//
//import java.time.LocalDateTime;
//@Entity
//public class Question {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer id;
//
//    @Column(length = 200)
//    private String subject;
//
//    @Column(columnDefinition = "TEXT")
//    private String content;
//
//    private LocalDateTime createDate;
//    public void setSubject(String subject) {
//        this.subject = subject;
//    }
//
//    public void setCreateDate(LocalDateTime createDate) {
//        this.createDate = createDate;
//    }
//
//    public String getSubject() {
//        return subject;
//    }
//    public void setContent(String content) {
//        this.content = content;
//    }
//}

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
@Entity
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 200)
    private String subject;

    @Column(columnDefinition = "TEXT")
    private String content;

    private LocalDateTime createDate;
}