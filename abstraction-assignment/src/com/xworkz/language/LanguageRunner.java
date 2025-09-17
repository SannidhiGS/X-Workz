package com.xworkz.language;

import com.xworkz.language.impl.DuolingoImpl;

public class LanguageRunner {
    public static void main(String[] args) {
        LanguageLearning learning = new DuolingoImpl();
        learning.startLesson();
        learning.reviewWords();
        learning.takeQuiz();
    }
}
