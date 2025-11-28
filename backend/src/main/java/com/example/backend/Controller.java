package com.example.backend;

import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
public class Controller {

    private final DBService dbService;

    public Controller(DBService dbService) {
        this.dbService = dbService;
    }

    @PostMapping("/add")
    public Mono<Boolean> addNameDB(@RequestBody Map map){
        String name = (String) map.get("name");
        return dbService.addName(name);
    }

    @GetMapping("/get/{id}")
    public Mono<String> getNameByIDDB(@PathVariable String id){
        return dbService.getNameById(Integer.parseInt(id));
    }
}
