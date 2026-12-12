package com.aashir.workout_plateau_detector;

import jakarta.persistence.*;
import java.time.LocalDate;


@Entity   // store this class as a table in the database
public class Workout {

    @Id                                                  // primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // DB numbers rows 1, 2, 3...
    private Long id;

    // TODO: 5 private fields: exercise name, date (LocalDate), weight in kg, reps, sets
    private String exerciseName;
    private LocalDate date;
    private double weight;
    private int reps;
    private int sets;

    protected Workout() {}   // the database library needs an empty constructor

    // TODO: constructor with your 5 fields (not id)
    public Workout(String exerciseName, LocalDate date, double weight, int reps, int sets){
        this.exerciseName=exerciseName;
        this.date=date;
        this.weight=weight;
        this.reps=reps;
        this.sets=sets;

    }
    // TODO: getters
    public Long getId(){
        return id;
    }
    public String getExerciseName(){
        return exerciseName;
    }
    public LocalDate getDate(){
        return date;
    }
    public double getWeight(){
        return weight;
    }
    public int getReps(){
        return reps;
    }
    public int getSets(){
        return sets;
    }
}