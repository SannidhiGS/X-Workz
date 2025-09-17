package com.xworkz.language.impl;

import com.xworkz.language.LanguageLearning;

public class DuolingoImpl implements LanguageLearning {

    @Override
    public void startLesson() {
        System.out.println("Starting a lesson in Duolingo...");
    }

    @Override
    public void reviewWords() {
        System.out.println("Reviewing words in Duolingo...");
    }

    @Override
    public void takeQuiz() {
        System.out.println("Taking a quiz in Duolingo...");
    }
}
