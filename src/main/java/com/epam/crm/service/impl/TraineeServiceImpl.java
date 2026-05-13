package com.epam.crm.service.impl;

import com.epam.crm.dao.TraineeDao;
import com.epam.crm.entity.Trainee;
import com.epam.crm.service.TraineeService;
import com.epam.crm.util.CredentialGenerator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
public class TraineeServiceImpl implements TraineeService {
    private TraineeDao traineeDao;
    private CredentialGenerator credentialGenerator;

    @Autowired
    public void setTraineeDao(TraineeDao traineeDao) {
        this.traineeDao = traineeDao;
    }

    @Autowired
    public void setCredentialGenerator(CredentialGenerator credentialGenerator) {
        this.credentialGenerator = credentialGenerator;
    }

    @Override
    public Trainee createTrainee(Trainee trainee) {
        log.info("Creating trainee: firstName={}, lastName={}", trainee.getFirstName(), trainee.getLastName());
        Set<String> existingUsernames = traineeDao.findAll().stream()
                .map(Trainee::getUsername)
                .collect(Collectors.toSet());
        String username = credentialGenerator.generateUsername(trainee.getFirstName(), trainee.getLastName(), existingUsernames);
        String password = credentialGenerator.generatePassword();
        trainee.setUsername(username);
        trainee.setPassword(password);
        trainee.setActive(true);
        Trainee saved = traineeDao.save(trainee);
        log.info("Trainee created with id={}, username={}", saved.getUserId(), saved.getUsername());
        return saved;
    }

    @Override
    public Optional<Trainee> getTrainee(Long id) {
        log.info("Fetching trainee with id={}", id);
        return traineeDao.findById(id);
    }

    @Override
    public List<Trainee> getAllTrainees() {
        log.info("Fetching all trainees");
        return traineeDao.findAll();
    }

    @Override
    public Trainee updateTrainee(Trainee trainee) {
        log.info("Updating trainee with id={}", trainee.getUserId());
        return traineeDao.update(trainee);
    }

    @Override
    public void deleteTrainee(Long id) {
        log.info("Deleting trainee with id={}", id);
        traineeDao.delete(id);
    }
}
