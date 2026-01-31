package com.sujay.SentinelAuth_Backend.controller;


import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health")
public class HealthCheck {

    @PostMapping
    public ResponseEntity<?> checking(){
        return new ResponseEntity<>("Working", HttpStatus.OK);
    }



}
