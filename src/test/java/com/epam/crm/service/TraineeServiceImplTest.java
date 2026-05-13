package com.epam.crm.service;

import com.epam.crm.dao.TraineeDao;
import com.epam.crm.entity.Trainee;
import com.epam.crm.service.impl.TraineeServiceImpl;
import com.epam.crm.util.CredentialGenerator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TraineeServiceImplTest {
    @Mock
    private TraineeDao traineeDao;
    @Mock
    private CredentialGenerator credentialGenerator;
    private TraineeServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new TraineeServiceImpl();
        service.setTraineeDao(traineeDao);
        service.setCredentialGenerator(credentialGenerator);
    }

    @Test
    void createTrainee_setsUsernamePasswordAndActive() {
        Trainee input = buildTrainee(null, "John", "Smith");
        Trainee saved = buildTrainee(1L, "John", "Smith");
        saved.setUsername("John.Smith");
        saved.setPassword("randPass123");
        saved.setActive(true);
        when(traineeDao.findAll()).thenReturn(Collections.emptyList());
        when(credentialGenerator.generateUsername(eq("John"), eq("Smith"), any(Set.class))).thenReturn("John.Smith");
        when(credentialGenerator.generatePassword()).thenReturn("randPass123");
        when(traineeDao.save(any(Trainee.class))).thenReturn(saved);
        Trainee result = service.createTrainee(input);
        assertEquals("John.Smith", result.getUsername());
        assertEquals("randPass123", result.getPassword());
        assertTrue(result.isActive());
        verify(traineeDao).save(any(Trainee.class));
    }

    @Test
    void getTrainee_existingId_returnsTrainee() {
        Trainee trainee = buildTrainee(1L, "Alice", "J");
        when(traineeDao.findById(1L)).thenReturn(Optional.of(trainee));
        Optional<Trainee> result = service.getTrainee(1L);
        assertTrue(result.isPresent());
        assertEquals("Alice", result.get().getFirstName());
    }

    @Test
    void getTrainee_nonExistingId_returnsEmpty() {
        when(traineeDao.findById(999L)).thenReturn(Optional.empty());
        assertFalse(service.getTrainee(999L).isPresent());
    }

    @Test
    void getAllTrainees_returnsList() {
        List<Trainee> list = List.of(buildTrainee(1L, "A", "B"), buildTrainee(2L, "C", "D"));
        when(traineeDao.findAll()).thenReturn(list);
        assertEquals(2, service.getAllTrainees().size());
    }

    @Test
    void updateTrainee_delegatesToDao() {
        Trainee trainee = buildTrainee(1L, "Alice", "J");
        when(traineeDao.update(trainee)).thenReturn(trainee);
        Trainee result = service.updateTrainee(trainee);
        assertEquals(trainee, result);
        verify(traineeDao).update(trainee);
    }

    @Test
    void deleteTrainee_delegatesToDao() {
        service.deleteTrainee(1L);
        verify(traineeDao).delete(1L);
    }

    private Trainee buildTrainee(Long id, String firstName, String lastName) {
        Trainee t = new Trainee();
        t.setUserId(id);
        t.setFirstName(firstName);
        t.setLastName(lastName);
        return t;
    }
}
