package com.epam.crm.service;

import com.epam.crm.entity.Trainer;

import java.util.List;
import java.util.Optional;

public interface TrainerService {
    Trainer createTrainer(Trainer trainer);

    Optional<Trainer> getTrainer(Long id);

    List<Trainer> getAllTrainers();

    Trainer updateTrainer(Trainer trainer);
}
