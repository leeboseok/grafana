package com.study.gra;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @GetMapping("/")
    public String main(){
        return "main.html";
    }

    @GetMapping("/hello")
    public String hello() {
        return "hello.html";
    }
}
