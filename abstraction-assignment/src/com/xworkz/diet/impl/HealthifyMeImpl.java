package com.xworkz.diet.impl;

import com.xworkz.diet.DietPlanService;

public class HealthifyMeImpl implements DietPlanService {

    @Override
    public void createPlan() {
        System.out.println("Creating diet plan in HealthifyMe...");
    }

    @Override
    public void trackMeal() {
        System.out.println("Tracking meal in HealthifyMe...");
    }

    @Override
    public void adjustCalories() {
        System.out.println("Adjusting calories in HealthifyMe...");
    }
}
