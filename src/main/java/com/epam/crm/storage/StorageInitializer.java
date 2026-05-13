package com.epam.crm.storage;

import com.epam.crm.entity.Trainee;
import com.epam.crm.entity.Trainer;
import com.epam.crm.entity.Training;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.Arrays;
import java.util.Map;


@Slf4j
@Component
public class StorageInitializer {
    @Setter
    @Value("${storage.init.file}")
    private String initFilePath;
    private Map<Long, Trainee> traineeStorage;
    private Map<Long, Trainer> trainerStorage;
    private Map<Long, Training> trainingStorage;

    @Autowired
    public void setTraineeStorage(@Qualifier("traineeStorage") Map<Long, Trainee> traineeStorage) {
        this.traineeStorage = traineeStorage;
    }

    @Autowired
    public void setTrainerStorage(@Qualifier("trainerStorage") Map<Long, Trainer> trainerStorage) {
        this.trainerStorage = trainerStorage;
    }

    @Autowired
    public void setTrainingStorage(@Qualifier("trainingStorage") Map<Long, Training> trainingStorage) {
        this.trainingStorage = trainingStorage;
    }

    @PostConstruct
    public void init() {
        log.info("Initializing storage from file: {}", initFilePath);
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.registerModule(new JavaTimeModule());
            File file = new File(initFilePath);
            if (!file.exists()) {
                log.warn("Init file not found at '{}'. Storage will start empty.", initFilePath);
                return;
            }
            StorageData data = mapper.readValue(file, StorageData.class);
            if (data.getTrainees() != null) {
                Arrays.stream(data.getTrainees()).forEach(t -> {
                    traineeStorage.put(t.getUserId(), t);
                    log.debug("Loaded trainee: {}", t.getUsername());
                });
            }
            if (data.getTrainers() != null) {
                Arrays.stream(data.getTrainers()).forEach(t -> {
                    trainerStorage.put(t.getUserId(), t);
                    log.debug("Loaded trainer: {}", t.getUsername());
                });
            }
            if (data.getTrainings() != null) {
                Arrays.stream(data.getTrainings()).forEach(t -> {
                    trainingStorage.put(t.getTrainingId(), t);
                    log.debug("Loaded training: {}", t.getTrainingName());
                });
            }
            log.info("Storage initialized: {} trainees, {} trainers, {} trainings",
                    traineeStorage.size(), trainerStorage.size(), trainingStorage.size());
        } catch (Exception e) {
            log.error("Failed to initialize storage from file: {}", initFilePath, e);
        }
    }

    @Getter
    @Setter
    public static class StorageData {
        private Trainee[] trainees;
        private Trainer[] trainers;
        private Training[] trainings;
    }
}
