package com.epam.crm.service.impl;

import com.epam.crm.dao.TrainingDao;
import com.epam.crm.entity.Training;
import com.epam.crm.service.TrainingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class TrainingServiceImpl implements TrainingService {
    private TrainingDao trainingDao;

    @Autowired
    public void setTrainingDao(TrainingDao trainingDao) {
        this.trainingDao = trainingDao;
    }

    @Override
    public Training createTraining(Training training) {
        log.info("Creating training: name={}, type={}", training.getTrainingName(), training.getTrainingType());
        Training saved = trainingDao.save(training);
        log.info("Training created with id={}", saved.getTrainingId());
        return saved;
    }

    @Override
    public Optional<Training> getTraining(Long id) {
        log.info("Fetching training with id={}", id);
        return trainingDao.findById(id);
    }

    @Override
    public List<Training> getAllTrainings() {
        log.info("Fetching all trainings");
        return trainingDao.findAll();
    }
}
