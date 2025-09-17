// File: WalnutFinanceImpl.java
package com.xworkz.budget.impl;

import com.xworkz.budget.BudgetTracker;

public class WalnutFinanceImpl implements BudgetTracker {

    @Override
    public void addExpense() {
        System.out.println("Adding an expense in Walnut Finance...");
    }

    @Override
    public void viewReport() {
        System.out.println("Viewing expense report in Walnut Finance...");
    }

    @Override
    public void setBudget() {
        System.out.println("Setting monthly budget in Walnut Finance...");
    }
}
