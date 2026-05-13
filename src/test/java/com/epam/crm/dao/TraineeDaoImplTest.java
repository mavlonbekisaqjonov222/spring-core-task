package com.epam.crm.dao;

import com.epam.crm.dao.impl.TraineeDaoImpl;
import com.epam.crm.entity.Trainee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class TraineeDaoImplTest {
    private TraineeDaoImpl dao;
    private Map<Long, Trainee> storage;

    @BeforeEach
    void setUp() {
        storage = new HashMap<>();
        dao = new TraineeDaoImpl();
        dao.setStorage(storage);
    }

    @Test
    void save_assignsIdAndStoresTrainee() {
        Trainee trainee = buildTrainee(null, "Alice", "Johnson");
        Trainee saved = dao.save(trainee);
        assertNotNull(saved.getUserId());
        assertTrue(storage.containsKey(saved.getUserId()));
    }

    @Test
    void findById_existingId_returnsTrainee() {
        Trainee trainee = buildTrainee(1L, "Alice", "Johnson");
        storage.put(1L, trainee);
        Optional<Trainee> result = dao.findById(1L);
        assertTrue(result.isPresent());
        assertEquals("Alice", result.get().getFirstName());
    }

    @Test
    void findById_nonExistingId_returnsEmpty() {
        assertFalse(dao.findById(999L).isPresent());
    }

    @Test
    void findAll_returnsAllTrainees() {
        storage.put(1L, buildTrainee(1L, "Alice", "J"));
        storage.put(2L, buildTrainee(2L, "Bob", "W"));
        List<Trainee> all = dao.findAll();
        assertEquals(2, all.size());
    }

    @Test
    void update_existingTrainee_updatesAndReturns() {
        Trainee trainee = buildTrainee(1L, "Alice", "Johnson");
        storage.put(1L, trainee);
        trainee.setAddress("New Address");
        Trainee updated = dao.update(trainee);
        assertEquals("New Address", updated.getAddress());
    }

    @Test
    void update_nonExistingTrainee_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> dao.update(buildTrainee(999L, "Ghost", "User")));
    }

    @Test
    void delete_existingId_removesFromMap() {
        storage.put(1L, buildTrainee(1L, "Alice", "J"));
        dao.delete(1L);
        assertFalse(storage.containsKey(1L));
    }

    @Test
    void delete_nonExistingId_doesNotThrow() {
        assertDoesNotThrow(() -> dao.delete(999L));
    }

    @Test
    void setStorage_withExistingKeys_syncesCounter() {
        Map<Long, Trainee> preloaded = new HashMap<>();
        preloaded.put(50L, buildTrainee(50L, "Pre", "Loaded"));
        dao.setStorage(preloaded);
        Trainee saved = dao.save(buildTrainee(null, "New", "User"));
        assertTrue(saved.getUserId() > 50L);
    }

    private Trainee buildTrainee(Long id, String firstName, String lastName) {
        Trainee t = new Trainee();
        t.setUserId(id);
        t.setFirstName(firstName);
        t.setLastName(lastName);
        return t;
    }
}
