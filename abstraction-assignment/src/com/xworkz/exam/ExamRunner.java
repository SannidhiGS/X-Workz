// File: ExamRunner.java
package com.xworkz.exam;

import com.xworkz.exam.impl.CBSEExamImpl;

public class ExamRunner {
    public static void main(String[] args) {
        CBSEExamImpl exam = new CBSEExamImpl();
        exam.startExam();
        exam.submitAnswer();
        exam.viewResult();
    }
}
