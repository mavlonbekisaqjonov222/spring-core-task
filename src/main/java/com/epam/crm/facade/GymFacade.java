package com.epam.crm.facade;

import com.epam.crm.entity.Trainee;
import com.epam.crm.entity.Trainer;
import com.epam.crm.entity.Training;
import com.epam.crm.service.TraineeService;
import com.epam.crm.service.TrainerService;
import com.epam.crm.service.TrainingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Slf4j
@Component
public class GymFacade {
    private final TraineeService traineeService;
    private final TrainerService trainerService;
    private final TrainingService trainingService;

    @Autowired
    public GymFacade(TraineeService traineeService,
                     TrainerService trainerService,
                     TrainingService trainingService) {
        this.traineeService = traineeService;
        this.trainerService = trainerService;
        this.trainingService = trainingService;
        log.info("GymFacade initialized");
    }

    public Trainee createTrainee(Trainee trainee) {
        log.debug("Facade: createTrainee");
        return traineeService.createTrainee(trainee);
    }

    public Optional<Trainee> getTrainee(Long id) {
        log.debug("Facade: getTrainee id={}", id);
        return traineeService.getTrainee(id);
    }

    public List<Trainee> getAllTrainees() {
        log.debug("Facade: getAllTrainees");
        return traineeService.getAllTrainees();
    }

    public Trainee updateTrainee(Trainee trainee) {
        log.debug("Facade: updateTrainee id={}", trainee.getUserId());
        return traineeService.updateTrainee(trainee);
    }

    public void deleteTrainee(Long id) {
        log.debug("Facade: deleteTrainee id={}", id);
        traineeService.deleteTrainee(id);
    }

    public Trainer createTrainer(Trainer trainer) {
        log.debug("Facade: createTrainer");
        return trainerService.createTrainer(trainer);
    }

    public Optional<Trainer> getTrainer(Long id) {
        log.debug("Facade: getTrainer id={}", id);
        return trainerService.getTrainer(id);
    }

    public List<Trainer> getAllTrainers() {
        log.debug("Facade: getAllTrainers");
        return trainerService.getAllTrainers();
    }

    public Trainer updateTrainer(Trainer trainer) {
        log.debug("Facade: updateTrainer id={}", trainer.getUserId());
        return trainerService.updateTrainer(trainer);
    }

    public Training createTraining(Training training) {
        log.debug("Facade: createTraining");
        return trainingService.createTraining(training);
    }

    public Optional<Training> getTraining(Long id) {
        log.debug("Facade: getTraining id={}", id);
        return trainingService.getTraining(id);
    }

    public List<Training> getAllTrainings() {
        log.debug("Facade: getAllTrainings");
        return trainingService.getAllTrainings();
    }
}
