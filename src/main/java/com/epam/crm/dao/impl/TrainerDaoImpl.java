package com.epam.crm.dao.impl;

import com.epam.crm.dao.TrainerDao;
import com.epam.crm.entity.Trainer;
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
public class TrainerDaoImpl implements TrainerDao {
    private final AtomicLong idCounter = new AtomicLong(2000);
    private Map<Long, Trainer> storage;

    @Autowired
    public void setStorage(@Qualifier("trainerStorage") Map<Long, Trainer> storage) {
        this.storage = storage;
        storage.keySet().stream().max(Long::compareTo).ifPresent(max -> idCounter.set(max + 1));
    }

    @Override
    public Trainer save(Trainer trainer) {
        long id = idCounter.getAndIncrement();
        trainer.setUserId(id);
        storage.put(id, trainer);
        log.info("Saved trainer id={}, username={}", id, trainer.getUsername());
        return trainer;
    }

    @Override
    public Optional<Trainer> findById(Long id) {
        log.debug("Finding trainer by id={}", id);
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Trainer> findAll() {
        log.debug("Retrieving all trainers, count={}", storage.size());
        return new ArrayList<>(storage.values());
    }

    @Override
    public Trainer update(Trainer trainer) {
        if (!storage.containsKey(trainer.getUserId())) {
            log.warn("Trainer id={} not found for update", trainer.getUserId());
            throw new IllegalArgumentException("Trainer not found: " + trainer.getUserId());
        }
        storage.put(trainer.getUserId(), trainer);
        log.info("Updated trainer id={}", trainer.getUserId());
        return trainer;
    }
}
