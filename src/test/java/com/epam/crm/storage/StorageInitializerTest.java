package com.epam.crm.storage;

import com.epam.crm.entity.Trainee;
import com.epam.crm.entity.Trainer;
import com.epam.crm.entity.Training;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class StorageInitializerTest {
    private StorageInitializer buildInitializer(String filePath,
                                                Map<Long, Trainee> traineeMap,
                                                Map<Long, Trainer> trainerMap,
                                                Map<Long, Training> trainingMap) {
        StorageInitializer init = new StorageInitializer();
        init.setInitFilePath(filePath);
        init.setTraineeStorage(traineeMap);
        init.setTrainerStorage(trainerMap);
        init.setTrainingStorage(trainingMap);
        return init;
    }

    @Test
    void init_withValidFile_loadsAllEntities(@TempDir Path tempDir) throws IOException {
        String json = """
                {
                  "trainees": [{"userId":1,"firstName":"Alice","lastName":"Johnson",
                    "username":"Alice.Johnson","password":"pass","active":true,
                    "dateOfBirth":"1995-08-10","address":"789 Pine Rd"}],
                  "trainers": [{"userId":100,"firstName":"Carol","lastName":"Davis",
                    "username":"Carol.Davis","password":"pass","active":true,"specialization":"Cardio"}],
                  "trainings": [{"trainingId":500,"traineeId":1,"trainerId":100,
                    "trainingName":"Cardio Blast","trainingType":"Cardio",
                    "trainingDate":"2026-05-01","trainingDuration":45}]
                }
                """;
        Path file = tempDir.resolve("init-data.json");
        Files.writeString(file, json);
        Map<Long, Trainee> trainees = new HashMap<>();
        Map<Long, Trainer> trainers = new HashMap<>();
        Map<Long, Training> trainings = new HashMap<>();
        StorageInitializer init = buildInitializer(file.toString(), trainees, trainers, trainings);
        init.init();
        assertEquals(1, trainees.size());
        assertEquals("Alice", trainees.get(1L).getFirstName());
        assertEquals(1, trainers.size());
        assertEquals("Cardio", trainers.get(100L).getSpecialization());
        assertEquals(1, trainings.size());
        assertEquals("Cardio Blast", trainings.get(500L).getTrainingName());
    }

    @Test
    void init_withNonExistentFile_mapsRemainEmpty() {
        Map<Long, Trainee> trainees = new HashMap<>();
        Map<Long, Trainer> trainers = new HashMap<>();
        Map<Long, Training> trainings = new HashMap<>();
        StorageInitializer init = buildInitializer("/non/existent/file.json", trainees, trainers, trainings);
        init.init();
        assertTrue(trainees.isEmpty());
        assertTrue(trainers.isEmpty());
        assertTrue(trainings.isEmpty());
    }

    @Test
    void init_withEmptyArrays_mapsRemainEmpty(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("empty.json");
        Files.writeString(file, "{\"trainees\":[],\"trainers\":[],\"trainings\":[]}");
        Map<Long, Trainee> trainees = new HashMap<>();
        Map<Long, Trainer> trainers = new HashMap<>();
        Map<Long, Training> trainings = new HashMap<>();
        StorageInitializer init = buildInitializer(file.toString(), trainees, trainers, trainings);
        init.init();
        assertTrue(trainees.isEmpty());
        assertTrue(trainers.isEmpty());
        assertTrue(trainings.isEmpty());
    }

    @Test
    void init_withMalformedJson_doesNotThrow(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("bad.json");
        Files.writeString(file, "{ not valid json }");
        StorageInitializer init = buildInitializer(file.toString(), new HashMap<>(), new HashMap<>(), new HashMap<>());
        assertDoesNotThrow(init::init);
    }
}
