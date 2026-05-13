package com.epam.crm;

import com.epam.crm.config.AppConfig;
import com.epam.crm.entity.Trainee;
import com.epam.crm.entity.Trainer;
import com.epam.crm.entity.Training;
import com.epam.crm.facade.GymFacade;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.time.LocalDate;


@Slf4j
public class Main {
    public static void main(String[] args) {
        log.info("Starting Gym CRM application...");
        try (AnnotationConfigApplicationContext ctx =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {
            GymFacade facade = ctx.getBean(GymFacade.class);
            Trainee trainee = Trainee.builder()
                    .firstName("John")
                    .lastName("Smith")
                    .dateOfBirth(LocalDate.of(1990, 5, 15))
                    .address("123 Main St")
                    .build();
            Trainee created = facade.createTrainee(trainee);
            log.info("Created trainee: username={}, id={}", created.getUsername(), created.getUserId());
            Trainee trainee2 = Trainee.builder()
                    .firstName("John")
                    .lastName("Smith")
                    .dateOfBirth(LocalDate.of(1992, 3, 20))
                    .address("456 Oak Ave")
                    .build();
            Trainee created2 = facade.createTrainee(trainee2);
            log.info("Created trainee2 (duplicate): username={}", created2.getUsername());
            Trainer trainer = Trainer.builder()
                    .firstName("Jane")
                    .lastName("Doe")
                    .specialization("Yoga")
                    .build();
            Trainer createdTrainer = facade.createTrainer(trainer);
            log.info("Created trainer: username={}, id={}", createdTrainer.getUsername(), createdTrainer.getUserId());
            Training training = Training.builder()
                    .traineeId(created.getUserId())
                    .trainerId(createdTrainer.getUserId())
                    .trainingName("Morning Yoga")
                    .trainingType("Yoga")
                    .trainingDate(LocalDate.now())
                    .trainingDuration(60)
                    .build();
            Training createdTraining = facade.createTraining(training);
            log.info("Created training: id={}, name={}", createdTraining.getTrainingId(), createdTraining.getTrainingName());
            log.info("All trainees: {}", facade.getAllTrainees().size());
            log.info("All trainers: {}", facade.getAllTrainers().size());
            log.info("All trainings: {}", facade.getAllTrainings().size());
        }
    }
}
