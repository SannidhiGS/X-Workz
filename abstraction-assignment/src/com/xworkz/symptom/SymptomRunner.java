package com.xworkz.symptom;

import com.xworkz.symptom.impl.WebMDCheckerImpl;

public class SymptomRunner {
    public static void main(String[] args) {
        SymptomChecker checker = new WebMDCheckerImpl();
        checker.inputSymptoms();
        checker.suggestConditions();
        checker.recommendAction();
    }
}
