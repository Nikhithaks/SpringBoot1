package com.example.Springboot1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @Autowired
    private StudentService studentService2;

    @GetMapping("/fetch")
    public List<Student> getStudentdetails()
    {
        return studentService.getstudentdetails();
    }

    @GetMapping("fetch/{id}")
    public Student getstudentdetailsbyid(@PathVariable Long id)
    {
        return studentService.getstudentdetailsbyid(id);
    }

    @PostMapping("/insert")
    public Student insertdata(@RequestBody Student student)
    {
        return studentService.insertdata(student);
    }

    @PutMapping("update/{id}")
    public  Student updatedata(@PathVariable Long id,@RequestBody Student student1)
    {
        return studentService.updatedata(id, student1);
    }
    @DeleteMapping("/delete/{id}")
    public String deletedata(@PathVariable Long id)
    {
        return studentService.deletedata(id);
    }
}
