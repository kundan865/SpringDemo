package com.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @Autowired
    private Student s1;

    @Autowired
    private Student s2;
    @Autowired
    private Student s3;

    @Autowired
    private Student2 s11;

    @Autowired
    private Student2 s21;
    @Autowired
    private Student2 s31;


    @GetMapping("/")
    public void getStudentBean(){

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);

        System.out.println();
        System.out.println();


        System.out.println(s11);
        System.out.println(s21);
        System.out.println(s31);

    }
}
