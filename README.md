# Food Inventory Tracker

Food Inventory Tracker is a Java-based application that is designed to help users keep track of the food in their fridge to reduce unnecessary food and money waste.

## The Problem

Everyone has a fridge at home, but people often forget what food they have and when it's going to expire. This results in food and money waste. Keeping track of your groceries can be tedious since different items have many different expiration dates. This application solves that problem by allowing users to access a digital inventory of their food, track expiration dates and get reminders of upcoming expiring food items. It also saves inventory information so the user can access records even after restarting the program.

## How It Works

Food Inventory Tracker allows users to manage the food items in their fridge through a simple Java application with a menu.

When the application starts, it loads previously saved food inventory information from a CSV file. It then checks the expiration dates of stored food items and automatically displays notifications for items that are expired or approaching their expiration dates.

Users can interact with the application through a menu that allows them to:

1. Add new food items with their names, expiration dates, and quantities.
2. View all food items currently in their inventory.
3. Edit existing food item information.
4. Remove food items from the inventory.
5. Check the expiration status of food items.

Whenever inventory information is modified, the application saves the updated data to inventory.csv so that it is available the next time the program runs.

**System Architecture Design**

The following diagram illustrates the overall workflow of the application, including inventory loading, automatic expiration notifications, user interactions, and CSV data storage.

![Food Inventory Tracker System Flowchart](docs/Food%20Inventory%20Tracker%20Flowchart.drawio.png)

## Tech Stack

- **Language:** Java
- **Libraries:** ArrayList, LocalDate, ChronoUnit, PrintWriter, BufferedReader, FileReader, IOException
- **Data Storage:** CSV file (inventory.csv)
- **Development:** Git, GitHub, JDK 25
- **User Interface:** Command-line Interface (CLI)

## Installation and Setup

Before running the application, please install:
- Java Development Kit (JDK) 25
- Git.

Check java installation
```bash
java -version
javac -version
```

**Step 1: Clone the Repository**
  open terminal and execute
```bash
git clone https://github.com/tejasraj287/CS-193-Final-Project-.git
```
  
**Step 2: Navigate to Directory**
```bash
cd CS-193-Final-Project-
```
  
**Step 3: Compile the Program**
  Compile both java files using:
```bash
javac --enable-preview --release 25 Main.java FoodItem.java
```
Make sure the number here is the same version of JDK (25+) you have.

**Step 4: Run the Application**
```bash
java --enable-preview Main
```
  The application will start in terminal and ask for users name.
  The application automatically creates and updates inventory.csv file to store food inventory information. Run the application from the project directory so the file is saved in the right location.

## Sample Input and Output (Ran 11/29/2026)
**Sample Input**
```text
Please enter your name: Tejas

1. Add a Food Item
2. View Inventory
3. Edit Food Item
4. Remove Food Item
5. Check Expiry
6. Exit

Enter your choice: 1

Enter the name of food item: Milk
Enter the expiry date (YYYY-MM-DD): 2026-12-01
Enter the quantity: 2
```

**Sample Output**
```text
Welcome to Tejas's Fridge Tracker!

Milk added to inventory.

1. Add a Food Item
2. View Inventory
3. Edit Food Item
4. Remove Food Item
5. Check Expiry
6. Exit

Enter your choice: 2

Your fridge inventory:
1. Name: Milk, Expiry Date: 2026-12-01, Quantity: 2
```

**Example Automatic Notification**
```text
EXPIRATION NOTIFICATIONS:

REMINDER: Milk expires in 2 days.

You have 1 food items requiring attention.
```


## MVP

- [x] Add/Edit/Delete food items in inventory
- [x] Store expiration dates
- [x] Display items in the fridge
- [x] Show which foods are expiring soon or are expired
- [x] Save and load inventory using CSV file storage

## Roadmap 

- [ ] Barcode scanner to enter in food data
- [ ] Meal Planning
- [ ] Recipe recommendations based on foods available
- [x] Notifications before food expires

## Video Demo

Watch the project walkthrough here:
[Food Inventory Tracker Demo](https://youtu.be/LxB23wj5Y7Q)

## Author

**Tejas Raj**

[Github Profile](https://github.com/tejasraj287)
