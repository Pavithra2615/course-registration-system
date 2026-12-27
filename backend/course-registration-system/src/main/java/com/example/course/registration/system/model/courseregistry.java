package com.example.course.registration.system.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class courseregistry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;        //no need to provide the value

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMailid() {
        return mailid;
    }

    public void setMailid(String mailid) {
        this.mailid = mailid;
    }

    public String getCoursename() {
        return coursename;
    }

    public void setCoursename(String coursename) {
        this.coursename = coursename;
    }

    private String name;
    private String mailid;
    private String coursename;

    public courseregistry(String name, String mailid, String coursename) {
        this.name = name;
        this.mailid = mailid;
        this.coursename = coursename;
    }

    public courseregistry() {

    }
}

