package com.xworkz.meal;

import com.xworkz.meal.impl.MealImpl;

public class MealRunner {
    public static void main(String[] args) {
        MealTracker mealTracker=new MealImpl();
        mealTracker.addMeal();
        mealTracker.removeMeal();
        mealTracker.suggestRecipe();
    }
}
