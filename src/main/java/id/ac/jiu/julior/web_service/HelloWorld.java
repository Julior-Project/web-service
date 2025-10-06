package id.ac.jiu.julior.web_service;

import org.springframework.web.bind.annotation.*;

@RestController
public class HelloWorld {
   private String CURRENT_NAME = "einstein";
    @GetMapping("/hello")
    public String sayHello(){
        return "Hello, I'm Exel";
    }

    @GetMapping ("/myname")
    public String createName(@RequestParam String name){

        return "Hello, I'm " + name;
    }

    @PostMapping ("/myname")
    public String create(@RequestBody String name){
        this.CURRENT_NAME = name;
        return "Hello, I'm " + name;
    }
}
