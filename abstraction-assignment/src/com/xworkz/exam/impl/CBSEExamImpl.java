
package com.xworkz.exam.impl;

public class CBSEExamImpl implements ExamInterface {

    @Override
    public void startExam() {
        System.out.println("Starting the CBSE exam...");
    }

    @Override
    public void submitAnswer() {
        System.out.println("Submitting answers for CBSE exam...");
    }

    @Override
    public void viewResult() {
        System.out.println("Viewing CBSE exam results...");
    }
}
