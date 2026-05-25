package com.dailycodebuffer.spring_boot_demo.controller;

import com.dailycodebuffer.spring_boot_demo.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
public class HomeController {

    @RequestMapping("/Hellow")
    public String Hello(){
        return "Hello Wolrd";
    }

//    @RequestMapping(value = "/user" , method = RequestMethod.GET)
    @GetMapping("/user")
    public User user(){
        User user = new User();
        user.setId("1");
        user.setName("Abhishek");
        user.setEmailId("chautheabhishek@gmail.com");
        return user;
    }

    @GetMapping("{id}")
    public String pathvariable(@PathVariable  String id){
        return "The Path variable is:" + id ;
    }

    @GetMapping("/requestParam")
    public String requestParam(@RequestParam String name,
                               @RequestParam (name = "email",required = false ,defaultValue = "") String emailId){
        return "Your Name is : " + name + "and EmailId is : " + emailId;
     }
}
