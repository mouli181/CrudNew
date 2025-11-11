package com.example.newspring.repository;

import com.example.newspring.model.Trainer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TrainerRepository extends JpaRepository<Trainer,Long> {
    Trainer findByName(String name);
}
