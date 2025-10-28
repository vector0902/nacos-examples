package com.alibaba.nacos.example.spring.boot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class Controller1 {

    @RequestMapping("/r1")
    @ResponseBody
    String test(){
        return "r1";
    }
}

// http://localhost:9090/r1