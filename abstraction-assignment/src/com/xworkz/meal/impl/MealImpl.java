package com.xworkz.meal.impl;

import com.xworkz.meal.MealTracker;

public class MealImpl implements MealTracker {
    @Override
    public void addMeal() {
        System.out.println("Add the meal");
    }

    @Override
    public void removeMeal() {
        System.out.println("Remove the meal");
    }

    @Override
    public void suggestRecipe() {
        System.out.println("Suggest the recipe");
    }
}
