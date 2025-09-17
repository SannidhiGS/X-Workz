package com.xworkz.diet;

import com.xworkz.diet.impl.HealthifyMeImpl;

public class DietRunner {
    public static void main(String[] args) {
        DietPlanService diet = new HealthifyMeImpl();
        diet.createPlan();
        diet.trackMeal();
        diet.adjustCalories();
    }
}
