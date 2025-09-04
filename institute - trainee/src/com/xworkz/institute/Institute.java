package com.xworkz.institute;

import com.xworkz.institute.trainee.Trainee;

public class Institute {
    Trainee[] trainees = new Trainee[15];
    int index;

    public boolean addTrainee(Trainee trainee) {
        boolean isValid = false;
        if (trainee != null && index < trainees.length) {
            trainees[index++] = trainee;
            isValid = true;
        } else {
            System.out.println("Trainee is not valid or array is full");
        }
        return isValid;
    }

    public void getAllTraineeDetails() {
        for (Trainee trainee : trainees) {
            if (trainee != null) {
                System.out.println("Trainee Name: " + trainee.getTraineeName());
            }
        }
    }
}
