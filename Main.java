import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.time.temporal.ChronoUnit;
import java.time.format.DateTimeParseException;

void saveInventory(ArrayList<FoodItem> inventory) {
    try (PrintWriter pw = new PrintWriter("inventory.csv")) {
        for (FoodItem item : inventory) {
            pw.println(item.getName() + "," + item.getExpiryDate() + "," + item.getQuantity());
        }
    } catch (IOException e) {
        IO.println("Error saving inventory: " + e.getMessage());
    }
}

void loadInventory(ArrayList<FoodItem> inventory) {
    try (BufferedReader br = new BufferedReader(new FileReader("inventory.csv"))) {
        String line;
        while ((line = br.readLine()) != null) {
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

void main() {
    String choice = "";
    var inventory = new ArrayList<FoodItem>();
    loadInventory(inventory);

    while (!choice.equals("6")) {
        IO.println("My Fridge Tracker");
        IO.println("1. Add a Food Item");
        IO.println("2. View Inventory");
        IO.println("3. Edit Food Item");
        IO.println("4. Remove Food Item");
        IO.println("5. Check Expiry");
        IO.println("6. Exit");
        IO.println("Enter your choice:");
        choice = IO.readln();

        switch (choice) {
            case "1" -> {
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
            case "2" -> {
                if (inventory.isEmpty()) {
                    IO.println("Inventory is empty.");
                } else {
                    for (int i = 0; i < inventory.size(); i++) {
                        FoodItem item = inventory.get(i);
                        IO.println((i + 1) + ". Name: " + item.getName() + ", Expiry Date: " + item.getExpiryDate() + ", Quantity: " + item.getQuantity());
                    }
                }
            }
            case "3" -> {
                if (inventory.isEmpty()) {
                    IO.println("Inventory is empty.");
                } else {
                    for (int i = 0; i < inventory.size(); i++) {
                        FoodItem item = inventory.get(i);
                        IO.println((i + 1) + ". Name: " + item.getName() + ", Expiry Date: " + item.getExpiryDate() + ", Quantity: " + item.getQuantity());
                    }
                    try {
                        int number = Integer.parseInt(IO.readln("Enter which food item's number you want to edit: "));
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
            case "4" -> {
                if (inventory.isEmpty()) {
                    IO.println("Inventory is empty.");
                } else {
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
            case "5" -> {
                if (inventory.isEmpty()) {
                    IO.println("Inventory is empty.");
                } else {
                    LocalDate today = LocalDate.now();
                    for (FoodItem item : inventory) {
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
                IO.println("Exiting program");
            }
            default -> {
                IO.println("Invalid choice. Pick a number between 1 and 6.");
            }
        }
        IO.println();
    }
}
