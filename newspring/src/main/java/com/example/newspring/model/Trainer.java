package com.example.newspring.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Trainer {

    @Id
    private Long id;
    private String name;
    private String dep;

    public Trainer(){
        //default cons
    }

    public Trainer(Long id, String name, String dep) {
        this.id = id;
        this.name = name;
        this.dep = dep;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDep() {
        return dep;
    }

    public void setDep(String dep) {
        this.dep = dep;
    }
}
