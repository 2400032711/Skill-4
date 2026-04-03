package com.spring.entity;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


@Component
public class StudentAnno {

    @Value("102")
    private int studentId;

    @Value("Yashwanth")
    private String name;

    @Value("Spring")
    private String course;

    @Value("4")
    private int year;

    public void display() {
        System.out.println(studentId + " " + name + " " + course + " " + year);
    }
}