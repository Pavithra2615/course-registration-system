package com.example.course.registration.system.repository;

import com.example.course.registration.system.model.courseregistry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface courseregistryrepo  extends JpaRepository  <courseregistry,Integer> {



}
