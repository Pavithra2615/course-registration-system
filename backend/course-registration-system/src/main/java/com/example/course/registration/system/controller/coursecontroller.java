package com.example.course.registration.system.controller;


import com.example.course.registration.system.model.course;
import com.example.course.registration.system.model.courseregistry;
import com.example.course.registration.system.service.courseservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class coursecontroller {
    @Autowired
    courseservice cs;

    @GetMapping("courses")
    public List<course> avail()
    {
            return cs.avail();
    }

    @GetMapping("enrolled")
    public List<courseregistry> enrolled()
    {
        return cs.enrolled();
    }
    @PostMapping("registred")
    public String enrolledcourse(@RequestParam("name") String name,
                                 @RequestParam("mailid") String mailid,
                                 @RequestParam("coursename") String coursename)

    {
        cs.enrolledcourse(name,mailid,coursename);
        return "congratualtionss "  + name + "   course enrolled successfull    "   +     coursename;

    }
}
