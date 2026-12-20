package com.huongdanjava.springmvc;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class StudentController {

    @GetMapping("/students/{id}")
    public String students(@PathVariable("id") String id) {
        // process request

        return "students";
    }
}