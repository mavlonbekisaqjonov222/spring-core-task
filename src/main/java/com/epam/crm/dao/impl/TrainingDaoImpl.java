package com.epam.crm.dao.impl;

import com.epam.crm.dao.TrainingDao;
import com.epam.crm.entity.Training;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Slf4j
@Repository
public class TrainingDaoImpl implements TrainingDao {
    private final AtomicLong idCounter = new AtomicLong(3000);
    private Map<Long, Training> storage;

    @Autowired
    public void setStorage(@Qualifier("trainingStorage") Map<Long, Training> storage) {
        this.storage = storage;
        storage.keySet().stream().max(Long::compareTo).ifPresent(max -> idCounter.set(max + 1));
    }

    @Override
    public Training save(Training training) {
        long id = idCounter.getAndIncrement();
        training.setTrainingId(id);
        storage.put(id, training);
        log.info("Saved training id={}, name={}", id, training.getTrainingName());
        return training;
    }

    @Override
    public Optional<Training> findById(Long id) {
        log.debug("Finding training by id={}", id);
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Training> findAll() {
        log.debug("Retrieving all trainings, count={}", storage.size());
        return new ArrayList<>(storage.values());
    }
}
