package com.epam.crm.dao.impl;

import com.epam.crm.dao.TraineeDao;
import com.epam.crm.entity.Trainee;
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
public class TraineeDaoImpl implements TraineeDao {
    private final AtomicLong idCounter = new AtomicLong(1000);
    private Map<Long, Trainee> storage;

    @Autowired
    public void setStorage(@Qualifier("traineeStorage") Map<Long, Trainee> storage) {
        this.storage = storage;
        storage.keySet().stream().max(Long::compareTo).ifPresent(max -> idCounter.set(max + 1));
    }

    @Override
    public Trainee save(Trainee trainee) {
        long id = idCounter.getAndIncrement();
        trainee.setUserId(id);
        storage.put(id, trainee);
        log.info("Saved trainee id={}, username={}", id, trainee.getUsername());
        return trainee;
    }

    @Override
    public Optional<Trainee> findById(Long id) {
        log.debug("Finding trainee by id={}", id);
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Trainee> findAll() {
        log.debug("Retrieving all trainees, count={}", storage.size());
        return new ArrayList<>(storage.values());
    }

    @Override
    public Trainee update(Trainee trainee) {
        if (!storage.containsKey(trainee.getUserId())) {
            log.warn("Trainee id={} not found for update", trainee.getUserId());
            throw new IllegalArgumentException("Trainee not found: " + trainee.getUserId());
        }
        storage.put(trainee.getUserId(), trainee);
        log.info("Updated trainee id={}", trainee.getUserId());
        return trainee;
    }

    @Override
    public void delete(Long id) {
        if (storage.remove(id) != null) {
            log.info("Deleted trainee id={}", id);
        } else {
            log.warn("Trainee id={} not found for deletion", id);
        }
    }
}
