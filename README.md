# Personal Expense Tracker

A lightweight Java application built using `JOptionPane` pop-up dialogs. It allows users to record, categorize, and summarize daily expenses in Philippine Pesos (**PHP**) through interactive input and message boxes.

## Features

- **Add Expense:** Record an expense with a custom description, category, and amount via input dialogs.
- **Categorized Tracking:** Organize spending across five built-in categories:
  1. Food
  2. Transportation
  3. Shopping
  4. Bills
  5. Other
- **List Expenses:** View a chronological log of all recorded expenses with formatted currency values.
- **Total Expenses:** Check the total number of logged entries and overall spending.
- **Category Summary:** View a complete breakdown of total spending per category alongside the grand total.
- **Input Validation:** Handles invalid menu numbers, non-numeric amounts, zero/negative values, blank descriptions, and canceled dialogs without crashing.

## Prerequisites

- **Java Development Kit (JDK):** Version 8 or higher installed on your system.

## How to Run

1. **Save the source code** inside a standard Java class file (for example, `ExpenseTracker.java`):

   ```java
   import javax.swing.JOptionPane;

   public class ExpenseTracker {
       public static void main(String[] args) {
           // Paste your main method code here
       }
   }
   ```

2. **Compile the program** via terminal or command prompt:

   ```bash
   javac PersonalExpenseTracker.java
   ```

3. **Run the application:**

   ```bash
   java PersonalExpenseTracker
   ```

## Usage Guide

1. Run the program to open the **Personal Expense Tracker** menu dialog.
2. Enter a number from **1 to 5** corresponding to your desired action:
   - `1` — Follow the dialog prompts to enter the expense description, category number (`1`–`5`), and amount.
   - `2` — Display all recorded expenses.
   - `3` — View total expense count and total PHP spent.
   - `4` — View total spending broken down by category.
   - `5` — Exit the application.

## Contributors

- **Chenel**
- **Bayo**
- **Cañeda**
- **shammah**
