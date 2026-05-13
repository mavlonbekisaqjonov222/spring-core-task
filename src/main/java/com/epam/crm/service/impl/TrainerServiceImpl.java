package com.epam.crm.service.impl;

import com.epam.crm.dao.TrainerDao;
import com.epam.crm.entity.Trainer;
import com.epam.crm.service.TrainerService;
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
public class TrainerServiceImpl implements TrainerService {
    private TrainerDao trainerDao;
    private CredentialGenerator credentialGenerator;

    @Autowired
    public void setTrainerDao(TrainerDao trainerDao) {
        this.trainerDao = trainerDao;
    }

    @Autowired
    public void setCredentialGenerator(CredentialGenerator credentialGenerator) {
        this.credentialGenerator = credentialGenerator;
    }

    @Override
    public Trainer createTrainer(Trainer trainer) {
        log.info("Creating trainer: firstName={}, lastName={}", trainer.getFirstName(), trainer.getLastName());
        Set<String> existingUsernames = trainerDao.findAll().stream()
                .map(Trainer::getUsername)
                .collect(Collectors.toSet());
        String username = credentialGenerator.generateUsername(trainer.getFirstName(), trainer.getLastName(), existingUsernames);
        String password = credentialGenerator.generatePassword();
        trainer.setUsername(username);
        trainer.setPassword(password);
        trainer.setActive(true);
        Trainer saved = trainerDao.save(trainer);
        log.info("Trainer created with id={}, username={}", saved.getUserId(), saved.getUsername());
        return saved;
    }

    @Override
    public Optional<Trainer> getTrainer(Long id) {
        log.info("Fetching trainer with id={}", id);
        return trainerDao.findById(id);
    }

    @Override
    public List<Trainer> getAllTrainers() {
        log.info("Fetching all trainers");
        return trainerDao.findAll();
    }

    @Override
    public Trainer updateTrainer(Trainer trainer) {
        log.info("Updating trainer with id={}", trainer.getUserId());
        return trainerDao.update(trainer);
    }
}
