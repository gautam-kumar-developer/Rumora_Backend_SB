package com.project.chat.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping()
public class AuditController {
    @GetMapping("/health")
    public ResponseEntity<String> getHealth(){
        return new ResponseEntity<>("💕Server is running properly.",HttpStatus.OK);
    }
}
