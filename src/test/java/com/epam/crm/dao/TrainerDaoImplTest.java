package com.epam.crm.dao;

import com.epam.crm.dao.impl.TrainerDaoImpl;
import com.epam.crm.entity.Trainer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class TrainerDaoImplTest {
    private TrainerDaoImpl dao;
    private Map<Long, Trainer> storage;

    @BeforeEach
    void setUp() {
        storage = new HashMap<>();
        dao = new TrainerDaoImpl();
        dao.setStorage(storage);
    }

    @Test
    void save_assignsIdAndStoresTrainer() {
        Trainer saved = dao.save(buildTrainer(null, "Jane", "Doe", "Yoga"));
        assertNotNull(saved.getUserId());
        assertTrue(storage.containsKey(saved.getUserId()));
    }

    @Test
    void findById_existingId_returnsTrainer() {
        storage.put(100L, buildTrainer(100L, "Carol", "Davis", "Cardio"));
        assertTrue(dao.findById(100L).isPresent());
    }

    @Test
    void findById_nonExistingId_returnsEmpty() {
        assertFalse(dao.findById(999L).isPresent());
    }

    @Test
    void findAll_returnsAllTrainers() {
        storage.put(100L, buildTrainer(100L, "Carol", "D", "Cardio"));
        storage.put(101L, buildTrainer(101L, "Dan", "M", "Strength"));
        List<Trainer> all = dao.findAll();
        assertEquals(2, all.size());
    }

    @Test
    void update_existingTrainer_updatesAndReturns() {
        storage.put(100L, buildTrainer(100L, "Carol", "Davis", "Cardio"));
        Trainer trainer = buildTrainer(100L, "Carol", "Davis", "Pilates");
        Trainer updated = dao.update(trainer);
        assertEquals("Pilates", updated.getSpecialization());
    }

    @Test
    void update_nonExistingTrainer_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> dao.update(buildTrainer(999L, "Ghost", "User", "None")));
    }

    @Test
    void setStorage_withExistingKeys_syncesCounter() {
        Map<Long, Trainer> preloaded = new HashMap<>();
        preloaded.put(500L, buildTrainer(500L, "Pre", "Loaded", "X"));
        dao.setStorage(preloaded);
        Trainer saved = dao.save(buildTrainer(null, "New", "User", "Y"));
        assertTrue(saved.getUserId() > 500L);
    }

    private Trainer buildTrainer(Long id, String firstName, String lastName, String spec) {
        Trainer t = new Trainer();
        t.setUserId(id);
        t.setFirstName(firstName);
        t.setLastName(lastName);
        t.setSpecialization(spec);
        return t;
    }
}
