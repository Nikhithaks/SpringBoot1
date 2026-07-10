package com.example.Springboot1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepo studentRepo;

    public List<Student> getstudentdetails() {
        return studentRepo.findAll();
    }

@GetMapping("fetch/{id}")
    public Student getstudentdetailsbyid(Long id) {
        return (Student) studentRepo.findById(id).orElse(null);
    }

    public Student insertdata(Student student) {
        return studentRepo.save(student);
    }

    public Student updatedata(Long id,Student student1) {
        Student r= (Student) studentRepo.findById(id).orElse(null);
        r.setName(student1.getName());
        r.setAge(student1.getAge());
        return studentRepo.save(r);
    }

    public String deletedata(Long id) {
        studentRepo.deleteById(id);
        return "data successfully deleted";
    }
}
