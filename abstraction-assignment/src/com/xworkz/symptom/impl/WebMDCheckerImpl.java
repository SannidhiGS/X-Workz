package com.xworkz.symptom.impl;

import com.xworkz.symptom.SymptomChecker;

public class WebMDCheckerImpl implements SymptomChecker {

    @Override
    public void inputSymptoms() {
        System.out.println("Inputting symptoms in WebMD Checker...");
    }

    @Override
    public void suggestConditions() {
        System.out.println("Suggesting possible conditions in WebMD Checker...");
    }

    @Override
    public void recommendAction() {
        System.out.println("Recommending actions in WebMD Checker...");
    }
}
