package com.sts_CRUD.DB.Project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.sts_CRUD.DB.Project.entity.StudentEntity;
import com.sts_CRUD.DB.Project.service.StudentService;

@Controller
public class StudentWebController {

    @Autowired
    private StudentService service;

    @GetMapping("/register")
    public String showForm(Model model) {
        model.addAttribute("student", new StudentEntity());
        return "register";  
    }

    @PostMapping("/register")
    public String submitForm(@ModelAttribute StudentEntity student) {
        service.saveStudent(student);
        return "redirect:/register?success";
    }
}

