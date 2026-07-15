package com.Anuj.Learn.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Anuj.Learn.Models.StudentModel;

public interface StudentRepository extends JpaRepository<StudentModel, Integer>{

}
