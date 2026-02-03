package com.example.demo.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class HomeController {
    @GetMapping
    public String index(){
        return "Hello from Spring boot";
    }
    @GetMapping("/welcome")
    public String welcome(@RequestParam("name") String name){
        return "Helloooo "+name;
    }
    @GetMapping("/greetUser/{name}")
    public String greetUser(@PathVariable String name){
        return "Hellooooo "+name;
    }
    @GetMapping("/user/{userId}")
    public String greetUserById(@PathVariable int UserId){
        return "Welcome "+UserId;
    }

}
