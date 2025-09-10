package com.xworkz.institute;

import com.xworkz.institute.trainee.Trainee;



public class Institute {
    public Institute(int size) {
        trainees = new Trainee[size];
    }

    public Trainee[] trainees;
    int index;

    public boolean addTrainee(Trainee trainee) {
        boolean isAdded = false;
        if (trainee != null) {
            trainees[index++] = trainee;
            isAdded = true;
        } else {
            System.out.println("Invalid data");
        }
        return isAdded;
    }

    public int getAllTraineeDetails() {
        System.out.println("All the trainee details are:");
        for (Trainee trainee : trainees) {
            if (trainee != null) {
                System.out.println("Trainee ID: " + trainee.getTraineeId());
                System.out.println("Trainee Name: " + trainee.getTraineeName());
                System.out.println("Course: " + trainee.getCourse());
                System.out.println("Batch: " + trainee.getBatch());
                System.out.println("Age: " + trainee.getAge());
                System.out.println("Fees: " + trainee.getFees());
                System.out.println("----------------------------------");
            }
        }
        return 0;
    }

    public String updateTraineeNameById(int id, String name) {
        if (id != 0) {
            for (Trainee trainee : trainees) {
                if (id == trainee.getTraineeId()) {
                    trainee.setTraineeName(name);
                }
            }
        }
        return name;
    }

    public String updateCourseById(int id, String course) {
        if (id != 0) {
            for (Trainee trainee : trainees) {
                if (id == trainee.getTraineeId()) {
                    trainee.setCourse(course);
                }
            }
        }
        return course;
    }

    public String updateBatchById(int id, String batch) {
        if (id != 0) {
            for (Trainee trainee : trainees) {
                if (id == trainee.getTraineeId()) {
                    trainee.setBatch(batch);
                }
            }
        }
        return batch;
    }

    public int updateAgeById(int id, int newAge) {
        if (id != 0) {
            for (Trainee trainee : trainees) {
                if (id == trainee.getTraineeId()) {
                    trainee.setAge(newAge);
                }
            }
        }
        return newAge;
    }

    public double updateFeesById(int id, double newFees) {
        if (id != 0) {
            for (Trainee trainee : trainees) {
                if (id == trainee.getTraineeId()) {
                    trainee.setFees(newFees);
                }
            }
        }
        return newFees;
    }

    public boolean getTraineeNameById(int id) {
        String name = null;
        for (Trainee trainee : trainees) {
            if (id == trainee.getTraineeId()) {
                name = trainee.getTraineeName();
            }
        }
        return name;
    }

}

