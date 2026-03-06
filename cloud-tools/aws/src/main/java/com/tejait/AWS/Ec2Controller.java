package com.tejait.aws;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("ec2")
public class Ec2Controller {

    @GetMapping("welcome")
    public String welcome(){
        return "Welcome Manjith";
    }

    @GetMapping("Hello")
    public String hello(){
        return "Hello Manjith";
    }

}
