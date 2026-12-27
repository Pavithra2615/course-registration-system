package com.example.course.registration.system.service;


import com.example.course.registration.system.model.course;
import com.example.course.registration.system.model.courseregistry;
import com.example.course.registration.system.repository.courseregistryrepo;
import com.example.course.registration.system.repository.courserepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class courseservice {
    @Autowired
    courserepo cr;
    @Autowired
    courseregistryrepo crr;

    public List<course> avail() {
        return cr.findAll();
    }

    public List<courseregistry> enrolled() {
        return crr.findAll();
    }

    public void enrolledcourse(String name, String mailid, String coursename) {
        courseregistry cr=new courseregistry(name,mailid,coursename);
        crr.save(cr);
        
    }
}
