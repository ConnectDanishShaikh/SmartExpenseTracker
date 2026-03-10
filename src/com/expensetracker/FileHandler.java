package com.expensetracker;

import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    private static final String FILE_NAME = "expenses.txt";

    public static void saveExpenses(ArrayList<Expense> expenses) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Expense e : expenses) {
                writer.write(e.toString());
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    public static ArrayList<Expense> loadExpenses() {

        ArrayList<Expense> expenses = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                Expense expense = new Expense(
                        data[0],
                        Double.parseDouble(data[1]),
                        data[2]
                );

                expenses.add(expense);
            }

        } catch (IOException e) {
            System.out.println("No previous data found.");
        }

        return expenses;
    }
}