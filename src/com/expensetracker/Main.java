package com.expensetracker;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ExpenseManager manager = new ExpenseManager();

        manager.getExpenses().addAll(FileHandler.loadExpenses());

        while (true) {

            System.out.println("\n1 Add Expense");
            System.out.println("2 View Expenses");
            System.out.println("3 Total Expense");
            System.out.println("4 Category Analysis");
            System.out.println("5 Delete Expense");
            System.out.println("6 Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter date: ");
                    String date = sc.nextLine();

                    Expense expense = new Expense(category, amount, date);

                    manager.addExpense(expense);

                    break;

                case 2:
                    manager.showExpenses();
                    break;

                case 3:
                    System.out.println("Total Expense: " + manager.getTotalExpense());
                    break;

                case 4:
                    manager.categoryAnalysis();
                    break;

                case 5:

                    manager.showExpenses();

                    System.out.print("Enter index to delete: ");

                    int index = sc.nextInt();

                    manager.deleteExpense(index);

                    break;

                case 6:
                    FileHandler.saveExpenses(manager.getExpenses());
                    System.out.println("Data saved.");
                    return;
            }
        }
    }
}