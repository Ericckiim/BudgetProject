# Budget Tracker Project

## What will the application do?

My application will be a budget tracker that has functions such as:
- Setting a monthly spending limit
- Input expenses/income with amount and category
- Have the monthly budget adjust in respect to inputted expenses/income
- Provide a summary for each category showing total expenses and total income for the category, as well as showing total income/expenses and remaining monthly budget
- Edit expenses/income and change the name, amount or category

## Who will use this application?

This application is for anyone that may have a difficult time with budgeting and keeping track of their finances. Although it is made with this audience in mind, anyone can utilize this application as money management is something everyone has to deal with.

## Why is this project of interest to me?

This project is of interest to me as I am someone that has the problem of not knowing whether or not I am able to buy a certain item based on the amount of money I am able to spend. By being able to set a monthly budget and keep track of my expenses/income, I will be able to easily determine whether or not I can purchase an item.

## User Stories
- As a user, I want to be able to set a monthly spending budget
- As a user, I want to be able to input expenses/income with the amount and what category they are (Adding X to Y)
- As a user, I want to be able to create custom categories
- As a user, I want the monthly budget to adjust based on the purchases and income that was inputted
- As a user, I want to be able to see the list of categories, list of expenses and list of incomes (View all X's in Y)
- As a user, I want to be able to see a summary that provides info on total expenses, total income and remaining budget
- As a user, I want to have the option to save the state of the BudgetSummary app to file
- As a user, I want to be able to choose an option to load the BudgetSummary app from file when starting

# Instructions for End User

- You can generate the first required action related to the user story "adding multiple Xs to a Y" by clicking on either View Expenses or View Incomes, then clicking add Expense/Income and filling in the required details
- You can generate the second required action related to the user story "adding multiple Xs to a Y" by selecting one of the expenses or incomes in the list and clicking Remove Expense/Income at the bottom of the screen
- You can locate my visual component on the main menu of the application
- You can save the state of my application by clicking save at the bottom of the screen
- You can reload the state of my application by either clicking load on startup, or by selecting the load option at the bottom of the screen

## Phase 4: Task 2

Event log for current session: 
Sun Mar 23 15:47:02 PDT 2025
Added Expense: Bread
Sun Mar 23 15:47:11 PDT 2025
Added Income: Salary
Sun Mar 23 15:47:21 PDT 2025
Added Expense: Shirt
Sun Mar 23 15:47:23 PDT 2025
Removed Expense: Shirt

## Phase 4: Task 3

If I had more time to work on my project, one thing I would've liked to change is the design of certain classes such as my BudgetTrackerGUI class. Currently I have all my code in one class, which is unorganized and can be difficult to understand. Changing the structure so that different responsibilities are in different classes would make it easier to read and more organized. Not only would it make the code cleaner to look at, but it would also help in debugging certain problems as I would be able to pinpoint the problem more efficiently. Another thing I would've liked to do if given more time is to add exceptions to my code as using exceptions makes the code more robust while also making it easier to detect bugs. For example, certain inputs can only take in certain values, so having exceptions to check for the correct values would make my project more robust. The final refactoring that I would have liked to do if given more time is to use more superclasses, interfaces and abstract classes to reduce the amount of duplicate code in my project. For example, the expense class and income class have very similar functionality so rather than having two seperate classes for each, it would be better to make a superclass which they both extend. This would make it easier to debug, as well as reduce the amount of code duplication.