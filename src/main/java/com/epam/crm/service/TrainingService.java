package com.epam.crm.service;

import com.epam.crm.entity.Training;

import java.util.List;
import java.util.Optional;

public interface TrainingService {
    Training createTraining(Training training);

    Optional<Training> getTraining(Long id);

    List<Training> getAllTrainings();
}
