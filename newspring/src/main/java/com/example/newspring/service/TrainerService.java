package com.example.newspring.service;

import com.example.newspring.model.Trainer;
import com.example.newspring.repository.TrainerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TrainerService {

    @Autowired
    private TrainerRepository tr;


    public List<Trainer> getTrainers() {
        return tr.findAll();
    }

    public Trainer addTrainer(Trainer t) {
        return tr.save(t);
    }

    public String delTrainer(Long id) {
        tr.deleteById(id);
        return "delete success";

    }

    public Trainer updateTrainer(Trainer trainer, Long id) {
        Optional<Trainer> t = tr.findById(id);

        if(t.isPresent()){
            Trainer tra = t.get();
            tra.setName(trainer.getName());
            tra.setDep(trainer.getDep());
            return tr.save(tra);
        }else{
            return null;
        }
    }

    public Optional<Trainer> getid(Long id) {
        return tr.findById(id);
    }

    public Trainer getName(String name) {
        return tr.findByName(name);
    }
}
