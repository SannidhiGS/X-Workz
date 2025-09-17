// File: BudgetRunner.java
package com.xworkz.budget;

import com.xworkz.budget.impl.WalnutFinanceImpl;

public class BudgetRunner {
    public static void main(String[] args) {
        BudgetTracker tracker = new WalnutFinanceImpl();
        tracker.addExpense();
        tracker.viewReport();
        tracker.setBudget();
    }
}
