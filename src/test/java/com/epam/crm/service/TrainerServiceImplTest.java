package com.epam.crm.service;

import com.epam.crm.dao.TrainerDao;
import com.epam.crm.entity.Trainer;
import com.epam.crm.service.impl.TrainerServiceImpl;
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
class TrainerServiceImplTest {
    @Mock
    private TrainerDao trainerDao;
    @Mock
    private CredentialGenerator credentialGenerator;
    private TrainerServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new TrainerServiceImpl();
        service.setTrainerDao(trainerDao);
        service.setCredentialGenerator(credentialGenerator);
    }

    @Test
    void createTrainer_setsUsernamePasswordAndActive() {
        Trainer input = buildTrainer(null, "Jane", "Doe", "Yoga");
        Trainer saved = buildTrainer(100L, "Jane", "Doe", "Yoga");
        saved.setUsername("Jane.Doe");
        saved.setPassword("securePass1");
        saved.setActive(true);
        when(trainerDao.findAll()).thenReturn(Collections.emptyList());
        when(credentialGenerator.generateUsername(eq("Jane"), eq("Doe"), any(Set.class))).thenReturn("Jane.Doe");
        when(credentialGenerator.generatePassword()).thenReturn("securePass1");
        when(trainerDao.save(any(Trainer.class))).thenReturn(saved);
        Trainer result = service.createTrainer(input);
        assertEquals("Jane.Doe", result.getUsername());
        assertTrue(result.isActive());
        verify(trainerDao).save(any(Trainer.class));
    }

    @Test
    void getTrainer_existingId_returnsTrainer() {
        Trainer trainer = buildTrainer(100L, "Carol", "Davis", "Cardio");
        when(trainerDao.findById(100L)).thenReturn(Optional.of(trainer));
        Optional<Trainer> result = service.getTrainer(100L);
        assertTrue(result.isPresent());
        assertEquals("Cardio", result.get().getSpecialization());
    }

    @Test
    void getTrainer_nonExistingId_returnsEmpty() {
        when(trainerDao.findById(999L)).thenReturn(Optional.empty());
        assertFalse(service.getTrainer(999L).isPresent());
    }

    @Test
    void getAllTrainers_returnsList() {
        List<Trainer> list = List.of(buildTrainer(100L, "A", "B", "X"), buildTrainer(101L, "C", "D", "Y"));
        when(trainerDao.findAll()).thenReturn(list);
        assertEquals(2, service.getAllTrainers().size());
    }

    @Test
    void updateTrainer_delegatesToDao() {
        Trainer trainer = buildTrainer(100L, "Carol", "Davis", "Cardio");
        when(trainerDao.update(trainer)).thenReturn(trainer);
        Trainer result = service.updateTrainer(trainer);
        assertEquals(trainer, result);
        verify(trainerDao).update(trainer);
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
