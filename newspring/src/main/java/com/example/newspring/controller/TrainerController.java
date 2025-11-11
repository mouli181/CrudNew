package com.example.newspring.controller;

import com.example.newspring.model.Trainer;
import com.example.newspring.service.TrainerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class TrainerController {

    @Autowired
    private TrainerService ts;

    @GetMapping("/get")
    public List<Trainer> getTrainers(){
        return ts.getTrainers();
    }

    @PostMapping("/add")
    public Trainer addTrainer(@RequestBody Trainer t){
        return ts.addTrainer(t);
    }

    @DeleteMapping("/del/{id}")
    public String delTrainer(@PathVariable Long id){
        return ts.delTrainer(id);
    }

    @PutMapping("/update/{id}")
    public Trainer updateTrainer(@RequestBody Trainer trainer,@PathVariable Long id){
        return ts.updateTrainer(trainer,id);
    }

    @GetMapping("/getid/{id}")
    public Optional<Trainer> getid(@PathVariable Long id){
        return ts.getid(id);
    }

    @GetMapping("/getname/{name}")
    public Trainer getname(@PathVariable String name){
        return ts.getName(name);
    }

}
