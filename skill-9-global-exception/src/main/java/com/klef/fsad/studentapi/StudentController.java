
package com.klef.fsad.studentapi;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class StudentController {

 Map<Integer,Student> students = new HashMap<>();

 public StudentController(){
  students.put(1,new Student(1,"Rahul","Computer Science"));
  students.put(2,new Student(2,"Anita","Electronics"));
  students.put(3,new Student(3,"Kiran","Mechanical"));
 }

 @GetMapping("/student/{id}")
 public Student getStudent(@PathVariable int id){

  if(id <= 0){
   throw new InvalidInputException("Student ID must be a positive number");
  }

  Student s = students.get(id);

  if(s == null){
   throw new StudentNotFoundException("Student with ID "+id+" not found");
  }

  return s;
 }

}
