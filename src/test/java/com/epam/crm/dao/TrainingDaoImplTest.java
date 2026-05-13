package com.epam.crm.dao;

import com.epam.crm.dao.impl.TrainingDaoImpl;
import com.epam.crm.entity.Training;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class TrainingDaoImplTest {
    private TrainingDaoImpl dao;
    private Map<Long, Training> storage;

    @BeforeEach
    void setUp() {
        storage = new HashMap<>();
        dao = new TrainingDaoImpl();
        dao.setStorage(storage);
    }

    @Test
    void save_assignsIdAndStoresTraining() {
        Training saved = dao.save(buildTraining(null, "Yoga Session"));
        assertNotNull(saved.getTrainingId());
        assertTrue(storage.containsKey(saved.getTrainingId()));
    }

    @Test
    void findById_existingId_returnsTraining() {
        storage.put(500L, buildTraining(500L, "Cardio Blast"));
        Optional<Training> result = dao.findById(500L);
        assertTrue(result.isPresent());
        assertEquals("Cardio Blast", result.get().getTrainingName());
    }

    @Test
    void findById_nonExistingId_returnsEmpty() {
        assertFalse(dao.findById(999L).isPresent());
    }

    @Test
    void findAll_returnsAllTrainings() {
        storage.put(500L, buildTraining(500L, "T1"));
        storage.put(501L, buildTraining(501L, "T2"));
        List<Training> all = dao.findAll();
        assertEquals(2, all.size());
    }

    @Test
    void setStorage_withExistingKeys_syncesCounter() {
        Map<Long, Training> preloaded = new HashMap<>();
        preloaded.put(9000L, buildTraining(9000L, "Existing"));
        dao.setStorage(preloaded);
        Training saved = dao.save(buildTraining(null, "New"));
        assertTrue(saved.getTrainingId() > 9000L);
    }

    private Training buildTraining(Long id, String name) {
        return Training.builder()
                .trainingId(id).traineeId(1L).trainerId(100L)
                .trainingName(name).trainingType("Cardio")
                .trainingDate(LocalDate.now()).trainingDuration(45)
                .build();
    }
}
