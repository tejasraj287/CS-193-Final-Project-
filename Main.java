import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.time.temporal.ChronoUnit;
import java.time.format.DateTimeParseException;

//Saves the current inventory to a csv file to store data.
void saveInventory(ArrayList<FoodItem> inventory) {
    try (PrintWriter pw = new PrintWriter("inventory.csv")) {
        for (FoodItem item : inventory) {
            pw.println(item.getName() + "," + item.getExpiryDate() + "," + item.getQuantity());
        }
    } catch (IOException e) {
        IO.println("Error saving inventory: " + e.getMessage());
    }
}

//Loads the previously stored inventory from csv file when program starts.
void loadInventory(ArrayList<FoodItem> inventory) {
    try (BufferedReader br = new BufferedReader(new FileReader("inventory.csv"))) {
        String line;
        while ((line = br.readLine()) != null) {
    
            //Separates each csv row into name, expiry date and quantity for each item.
            String[] parts = line.split(",");
            String name = parts[0];
            LocalDate expiryDate = LocalDate.parse(parts[1]);
            int quantity = Integer.parseInt(parts[2]);
            FoodItem item = new FoodItem(name, expiryDate, quantity);
            inventory.add(item);
        }
    } catch (IOException e) {
        IO.println("Error loading inventory: " + e.getMessage());
    }
}

//Automatically lets the user know if there are any expired or expriring soon food items.
void checkNotifications(ArrayList<FoodItem> inventory) {
    IO.println();
    IO.println("EXPIRATION NOTIFICATIONS:");
    IO.println();

    if (inventory.isEmpty()) {
        IO.println("Your fridge is empty.");
        return;
    }
    
    LocalDate today = LocalDate.now();
    boolean alerts = false;
    int alertCount = 0;

    for (FoodItem item : inventory) {
        int days = (int) ChronoUnit.DAYS.between(today, item.getExpiryDate());
        if (days < 0) {
            IO.println("WARNING: " + item.getName() + " has expired (" + Math.abs(days) + " days ago).");
            alerts = true;
            alertCount++;
        } else if (days == 0) {
            IO.println("WARNING: " + item.getName() + " expires today.");
            alerts = true;
            alertCount++;
        } else if (days <= 3) {
            IO.println("REMINDER: " + item.getName() + " expires in " + days + " days.");
            alerts = true;
            alertCount++;
        }
    }

    if (!alerts) {
        IO.println("No items are expiring soon.");
    } else {
        IO.println();
        IO.println("You have " + alertCount + " food items requiring attention.");
    }
    IO.println();
}

void main() {
    String owner = IO.readln("Please enter your name: ").trim();
    if (owner.equals("")) {
        owner = "User";
    }

    IO.println();
    IO.println("Welcome to " + owner + "'s Fridge Tracker!");
    IO.println("What would you like to do today?");
    IO.println();
    
    String choice = "";
    var inventory = new ArrayList<FoodItem>();
    loadInventory(inventory);
    checkNotifications(inventory);

    //Keeps displaying the menu until the user exits the program.
    while (!choice.equals("6")) {
        //IO.println("My Fridge Tracker");
        IO.println("1. Add a Food Item");
        IO.println("2. View Inventory");
        IO.println("3. Edit Food Item");
        IO.println("4. Remove Food Item");
        IO.println("5. Check Expiry");
        IO.println("6. Exit");
        IO.println();
        IO.println("Enter your choice:");
        choice = IO.readln();

        switch (choice) {
            //Adds a new food item to inventory after checking input.
            case "1" -> {
                IO.println();
                String name = IO.readln("Enter the name of food item: ").trim();
                
                if (name.equals("")) {
                    IO.println("Food name can't be empty.");
                } else {
                    try {
                        LocalDate expiryDate = LocalDate.parse(IO.readln("Enter the expiry date (YYYY-MM-DD): "));
                        int quantity = Integer.parseInt(IO.readln("Enter the quantity: "));

                        if (quantity <= 0) {
                            IO.println("Quantity must be greater than 0.");
                        } else {
                            FoodItem foodItem = new FoodItem(name, expiryDate, quantity);
                            inventory.add(foodItem);
                            saveInventory(inventory);
                            IO.println(name + " added to inventory.");
                        }
                    } catch (DateTimeParseException e) {
                        IO.println("Please enter valid date (YYYY-MM-DD).");
                    } catch (NumberFormatException e) {
                        IO.println("Quantity must be a valid number.");
                    }
                }
            }

            //Displays the inventory as a numbered list of items.
            case "2" -> {
                IO.println();
                if (inventory.isEmpty()) {
                    IO.println("Your fridge is empty.");
                } else {
                    IO.println("Your fridge inventory:");
                    for (int i = 0; i < inventory.size(); i++) {
                        FoodItem item = inventory.get(i);
                        IO.println((i + 1) + ". Name: " + item.getName() + ", Expiry Date: " + item.getExpiryDate() + ", Quantity: " + item.getQuantity());
                    }
                }
            }

            //User can edit food items in the inventory.
            case "3" -> {
                IO.println();
                if (inventory.isEmpty()) {
                    IO.println("Your fridge is empty.");
                } else {
                    IO.println("Your fridge inventory:");
                    for (int i = 0; i < inventory.size(); i++) {
                        FoodItem item = inventory.get(i);
                        IO.println((i + 1) + ". Name: " + item.getName() + ", Expiry Date: " + item.getExpiryDate() + ", Quantity: " + item.getQuantity());
                    }
                    try {
                        int number = Integer.parseInt(IO.readln("Enter which food item's number you want to edit: "));
                        
                        //Inventory starts with 1 so we subtract 1 to get the correct index in the list.
                        int index = number - 1;

                        if (index >= 0 && index < inventory.size()) {
                            FoodItem newItem = inventory.get(index);
                            String newName = IO.readln("Enter new name: ").trim();

                            if (newName.equals("")) {
                                IO.println("Food name can't be empty.");
                            } else {
                                try {
                                    LocalDate newExpiry = LocalDate.parse(IO.readln("Enter new expiry date: "));
                                    int newQuantity = Integer.parseInt(IO.readln("Enter new quantity: "));
                                    if (newQuantity <= 0) {
                                        IO.println("Quantity must be greater than 0.");
                                    } else {
                                        //Updates the food item with new values once inputs are checked.
                                        newItem.setName(newName);
                                        newItem.setExpiryDate(newExpiry);
                                        newItem.setQuantity(newQuantity);
                                        saveInventory(inventory);
                                        IO.println("Food item was updated.");
                                    }
                                } catch (DateTimeParseException e) {
                                    IO.println("Please enter valid date (YYYY-MM-DD).");
                                } catch (NumberFormatException e) {
                                    IO.println("Please enter a valid number for quantity.");
                                }
                            }
                        } else {
                            IO.println("Invalid item number.");
                        }
                    } catch (NumberFormatException e) {
                        IO.println("Please enter a valid number.");
                    }
                }
            }

            //User can remove food items from the inventory.
            case "4" -> {
                IO.println();
                if (inventory.isEmpty()) {
                    IO.println("Your fridge is empty.");
                } else {
                    IO.println("Your fridge inventory:");
                    for (int i = 0; i < inventory.size(); i++) {
                        FoodItem item = inventory.get(i);
                        IO.println((i + 1) + ". Name: " + item.getName() + ", Expiry Date: " + item.getExpiryDate() + ", Quantity: " + item.getQuantity());
                    }
                    try {
                        int number = Integer.parseInt(IO.readln("Enter which food item's number you want to remove: "));
                        int index = number - 1;

                        if (index >= 0 && index < inventory.size()) {
                            inventory.remove(index);
                            saveInventory(inventory);
                            IO.println("Food item was removed.");
                        } else {
                            IO.println("Invalid item number.");
                        }
                    } catch (NumberFormatException e) {
                        IO.println("Please enter a valid number.");
                    }
                }
            }

            //Shows user which items are expired, expiring soon or fresh based on todays date.
            case "5" -> {
                IO.println();
                if (inventory.isEmpty()) {
                    IO.println("Your fridge is empty.");
                } else {
                    LocalDate today = LocalDate.now();
                    IO.println("Expiry Status:");
                    for (FoodItem item : inventory) {

                        //Calculates the number of days between today and expiry date.
                        int days = (int) ChronoUnit.DAYS.between(today, item.getExpiryDate());
                        if (days < 0) {
                            IO.println(item.getName() + " - Expired (" + Math.abs(days) + " days ago)");
                        } else if (days <= 3) {
                            IO.println(item.getName() + " - Expiring soon (" + days + " days left)");
                        } else {
                            IO.println(item.getName() + " - Fresh (" + days + " days left)");
                        }
                    }
                }
            }
            case "6" -> {
                IO.println();
                IO.println("Thank you for using " + owner + "'s Fridge Tracker!");
                IO.println("Goodbye!");
            }
            default -> {
                IO.println("Invalid choice. Please pick a number between 1 and 6.");
            }
        }
        IO.println();
    }
}
