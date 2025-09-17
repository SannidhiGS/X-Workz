package com.xworkz.learning;

import com.xworkz.learning.impl.KhanAcademyImpl;

public class LearningRunner {
    public static void main(String[] args) {
        LearningTracker tracker = new KhanAcademyImpl();
        tracker.trackProgress();
        tracker.reviewLesson();
        tracker.takeTest();
    }
}
