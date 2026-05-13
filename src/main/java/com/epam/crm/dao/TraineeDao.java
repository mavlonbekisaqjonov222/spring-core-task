package com.epam.crm.dao;

import com.epam.crm.entity.Trainee;

import java.util.List;
import java.util.Optional;

public interface TraineeDao {
    Trainee save(Trainee trainee);

    Optional<Trainee> findById(Long id);

    List<Trainee> findAll();

    Trainee update(Trainee trainee);

    void delete(Long id);
}
