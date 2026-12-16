package com.example.quicknote_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TaskController {
    @GetMapping("/api/tasks")
    public String getTasks() {
        return "Bienvenid@ a mi QuickNote :3";
    }
    
}
