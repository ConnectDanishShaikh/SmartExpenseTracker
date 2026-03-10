package com.expensetracker;
import java.util.ArrayList;
import java.util.HashMap;

public class ExpenseManager {

    private ArrayList<Expense> expenses = new ArrayList<>();

    public void addExpense(Expense expense) {
        expenses.add(expense);
    }

    public void showExpenses() {

        for (int i = 0; i < expenses.size(); i++) {

            Expense e = expenses.get(i);

            System.out.println(i + " -> "
                    + e.getCategory()
                    + " "
                    + e.getAmount()
                    + " "
                    + e.getDate());
        }
    }

    public double getTotalExpense() {
        double total = 0;

        for (Expense e : expenses) {
            total += e.getAmount();
        }

        return total;
    }

    public void searchByCategory(String category) {

        boolean found = false;

        for (Expense e : expenses) {

            if (e.getCategory().equalsIgnoreCase(category)) {

                System.out.println(e.getCategory() + " "
                        + e.getAmount() + " "
                        + e.getDate());

                found = true;
            }
        }

        if (!found) {
            System.out.println("No expense found.");
        }
    }

    public void deleteExpense(int index) {

        if (index >= 0 && index < expenses.size()) {

            expenses.remove(index);

            System.out.println("Expense deleted.");

        } else {
            System.out.println("Invalid index.");
        }
    }

    public void monthlyReport() {

        double total = 0;

        for (Expense e : expenses) {
            total += e.getAmount();
        }

        System.out.println("Monthly Spending: " + total);
    }

    public ArrayList<Expense> getExpenses() {
        return expenses;
    }

    public void categoryAnalysis() {

        HashMap<String, Double> categoryTotal = new HashMap<>();

        for (Expense e : expenses) {

            String category = e.getCategory();
            double amount = e.getAmount();

            if (categoryTotal.containsKey(category)) {

                categoryTotal.put(category,
                        categoryTotal.get(category) + amount);

            } else {

                categoryTotal.put(category, amount);

            }
        }

        System.out.println("\nExpense Analysis:");

        for (String category : categoryTotal.keySet()) {

            System.out.println(category + " : " +
                    categoryTotal.get(category));
        }
    }
}