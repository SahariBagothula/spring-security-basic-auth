package spring.security.demo.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

@GetMapping("/hey")
    public String hey(){
        return "Hey Controller";
    }

@GetMapping("/hi")
    public String hi(){
        return "Hi Controller";
    }

@GetMapping("/hello")
    public String hello(){
        return "Hello Controller";
    }
    
}
