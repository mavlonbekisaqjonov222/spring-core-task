package com.epam.crm.facade;

import com.epam.crm.entity.Trainee;
import com.epam.crm.entity.Trainer;
import com.epam.crm.entity.Training;
import com.epam.crm.service.TraineeService;
import com.epam.crm.service.TrainerService;
import com.epam.crm.service.TrainingService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GymFacadeTest {
    @Mock
    private TraineeService traineeService;
    @Mock
    private TrainerService trainerService;
    @Mock
    private TrainingService trainingService;
    private GymFacade facade;

    @BeforeEach
    void setUp() {
        facade = new GymFacade(traineeService, trainerService, trainingService);
    }

    @Test
    void createTrainee_delegatesToService() {
        Trainee t = new Trainee();
        when(traineeService.createTrainee(t)).thenReturn(t);
        assertEquals(t, facade.createTrainee(t));
        verify(traineeService).createTrainee(t);
    }

    @Test
    void getTrainee_delegatesToService() {
        Trainee t = new Trainee();
        when(traineeService.getTrainee(1L)).thenReturn(Optional.of(t));
        assertTrue(facade.getTrainee(1L).isPresent());
    }

    @Test
    void getAllTrainees_delegatesToService() {
        when(traineeService.getAllTrainees()).thenReturn(List.of(new Trainee()));
        assertEquals(1, facade.getAllTrainees().size());
    }

    @Test
    void updateTrainee_delegatesToService() {
        Trainee t = new Trainee();
        t.setUserId(1L);
        when(traineeService.updateTrainee(t)).thenReturn(t);
        assertEquals(t, facade.updateTrainee(t));
    }

    @Test
    void deleteTrainee_delegatesToService() {
        facade.deleteTrainee(1L);
        verify(traineeService).deleteTrainee(1L);
    }

    @Test
    void createTrainer_delegatesToService() {
        Trainer t = new Trainer();
        when(trainerService.createTrainer(t)).thenReturn(t);
        assertEquals(t, facade.createTrainer(t));
    }

    @Test
    void getTrainer_delegatesToService() {
        Trainer t = new Trainer();
        when(trainerService.getTrainer(100L)).thenReturn(Optional.of(t));
        assertTrue(facade.getTrainer(100L).isPresent());
    }

    @Test
    void getAllTrainers_delegatesToService() {
        when(trainerService.getAllTrainers()).thenReturn(List.of(new Trainer()));
        assertEquals(1, facade.getAllTrainers().size());
    }

    @Test
    void updateTrainer_delegatesToService() {
        Trainer t = new Trainer();
        t.setUserId(100L);
        when(trainerService.updateTrainer(t)).thenReturn(t);
        assertEquals(t, facade.updateTrainer(t));
    }

    @Test
    void createTraining_delegatesToService() {
        Training tr = buildTraining(null, "Yoga");
        when(trainingService.createTraining(tr)).thenReturn(tr);
        assertEquals(tr, facade.createTraining(tr));
    }

    @Test
    void getTraining_delegatesToService() {
        Training tr = buildTraining(500L, "Yoga");
        when(trainingService.getTraining(500L)).thenReturn(Optional.of(tr));
        assertTrue(facade.getTraining(500L).isPresent());
    }

    @Test
    void getAllTrainings_delegatesToService() {
        when(trainingService.getAllTrainings()).thenReturn(List.of(buildTraining(500L, "T1")));
        assertEquals(1, facade.getAllTrainings().size());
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
