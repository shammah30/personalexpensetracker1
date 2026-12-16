/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.personalexpensetracker1;
import javax.swing.JOptionPane;
/**
 *
 * @author 
 */
public class PersonalExpenseTracker1 {

    public static void main(String[] args) {
        String expenses = "";
        double total = 0;

        double food = 0;
        double transportation = 0;
        double shopping = 0;
        double bills = 0;
        double other = 0;

        int count = 0;
        int choice = 0;

        while (choice != 5) {

            String menu = JOptionPane.showInputDialog(
                "PERSONAL EXPENSE TRACKER\n\n" +
                "1. Add Expense\n" +
                "2. List Expenses\n" +
                "3. Total Expenses\n" +
                "4. Category Summary\n" +
                "5. Exit\n\n" +
                "Enter your choice:"
            );

            if (menu == null) {
                break;
            }

            try {
                choice = Integer.parseInt(menu);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid choice!");
                continue;
            }

            switch (choice) {

                case 1:

                    String description = JOptionPane.showInputDialog(
                        "Enter expense description:"
                    );

                    if (description == null) {
                        break;
                    }

                    if (description.trim().isEmpty()) {
                        JOptionPane.showMessageDialog(null,
                            "Description cannot be empty!");
                        break;

                        String category = JOptionPane.showInputDialog(
                        "SELECT CATEGORY\n\n" +
                        "1. Food\n" +
                        "2. Transportation\n" +
                        "3. Shopping\n" +
                        "4. Bills\n" +
                        "5. Other\n\n" +
                        "Enter category number:"
                    );

                    if (category == null) {
                        break;
                    }

                    String amountInput = JOptionPane.showInputDialog(
                        "Enter amount:"
                    );

                    if (amountInput == null) {
                        break;
                    }

                    try {

                        double amount = Double.parseDouble(amountInput);

                        if (amount <= 0) {
                            JOptionPane.showMessageDialog(null,
                                "Amount must be greater than zero!");
                            break;
                        }

                        String categoryName = "";

                        switch (category) {

                            case "1":
                                categoryName = "Food";
                                food += amount;
                                break;
                                 
                            case "2":
                                categoryName = "Transportation";
                                transportation += amount;
                                break;
 
                            case "3":
                                categoryName = "Shopping";
                                shopping += amount;
                                break;

                                case "4":
                                categoryName = "Bills";
                                bills += amount;
                                break;

                            case "5":
                                categoryName = "Other";
                                other += amount;
                                break;

                            default:
                                JOptionPane.showMessageDialog(null,
                                    "Invalid category!");
                                break;
                        }

                        if (categoryName.equals("")) {
                            break;
                        }

                        count++;
                        total += amount;

                        expenses += "Expense #" + count + "\n" +
                                    "Description: " + description + "\n" +
                                    "Category: " + categoryName + "\n" +
                                    "Amount: PHP " + String.format("%.2f", amount) +
                                    "\n\n";

                        JOptionPane.showMessageDialog(null,
                            "Expense added successfully!");

                        
                    
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null,
                            "Please enter a valid amount!");
                    }

                    break;

    }
}
