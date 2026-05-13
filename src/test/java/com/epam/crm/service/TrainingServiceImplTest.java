package com.epam.crm.service;

import com.epam.crm.dao.TrainingDao;
import com.epam.crm.entity.Training;
import com.epam.crm.service.impl.TrainingServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TrainingServiceImplTest {
    @Mock
    private TrainingDao trainingDao;
    private TrainingServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new TrainingServiceImpl();
        service.setTrainingDao(trainingDao);
    }

    @Test
    void createTraining_savesAndReturns() {
        Training input = buildTraining(null, "Yoga");
        Training saved = buildTraining(500L, "Yoga");
        when(trainingDao.save(input)).thenReturn(saved);
        Training result = service.createTraining(input);
        assertEquals(500L, result.getTrainingId());
        verify(trainingDao).save(input);
    }

    @Test
    void getTraining_existingId_returnsTraining() {
        Training training = buildTraining(500L, "Cardio Blast");
        when(trainingDao.findById(500L)).thenReturn(Optional.of(training));
        Optional<Training> result = service.getTraining(500L);
        assertTrue(result.isPresent());
        assertEquals("Cardio Blast", result.get().getTrainingName());
    }

    @Test
    void getTraining_nonExistingId_returnsEmpty() {
        when(trainingDao.findById(999L)).thenReturn(Optional.empty());
        assertFalse(service.getTraining(999L).isPresent());
    }

    @Test
    void getAllTrainings_returnsList() {
        List<Training> list = List.of(buildTraining(500L, "T1"), buildTraining(501L, "T2"));
        when(trainingDao.findAll()).thenReturn(list);
        assertEquals(2, service.getAllTrainings().size());
    }

    private Training buildTraining(Long id, String name) {
        return Training.builder()
                .trainingId(id)
                .traineeId(1L)
                .trainerId(100L)
                .trainingName(name)
                .trainingType("Cardio")
                .trainingDate(LocalDate.now())
                .trainingDuration(45)
                .build();
    }
}
