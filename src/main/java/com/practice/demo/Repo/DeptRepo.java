package com.practice.demo.Repo;

import com.practice.demo.Entity.Dept;
import org.springframework.data.jpa.repository.JpaRepository;

//we will dont make any class we will just extend jpa repo to get more supportive methods
public interface DeptRepo extends JpaRepository<Dept,Long> {
}
