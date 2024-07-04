package org.example.Springcontroller;

import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
public class Controller {
    @GetMapping("/")
    public String index() {
        return "Greetings from Spring Boot!";
    }

    @PostMapping("/details")
    private void insert(@RequestBody Details details){
        Details d = new Details(details.getName(), details.getAge());
        d.insert();
    }

    @GetMapping("/{name}")
    private String print(@PathVariable("name") String name){
        Details detail = Details.returnByName(name);
        if(Objects.nonNull(detail)) {
            return detail.toString();
        }
        return "not found";
    }


}