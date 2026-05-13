package com.epam.crm.service;

import com.epam.crm.entity.Trainee;

import java.util.List;
import java.util.Optional;

public interface TraineeService {
    Trainee createTrainee(Trainee trainee);

    Optional<Trainee> getTrainee(Long id);

    List<Trainee> getAllTrainees();

    Trainee updateTrainee(Trainee trainee);

    void deleteTrainee(Long id);
}
