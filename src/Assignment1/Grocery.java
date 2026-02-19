package Assignment1;
import java.util.Scanner;
public class Grocery {
public static void printInventory(String[] names, double[] prices, int[] stocks){
    for (int i=0; i<names.length;i++){
    if (names[i] != null){
    System.out.println("Name: " + names[i]);
    System.out.println("Price: " + prices[i]);
    System.out.println("Stock: " + stocks[i]);
    }
    }   
}
public static void main(String[] args) {
        String[] itemNames = new String[10];
        double[] itemPrices = new double[10];
        int[] itemStocks = new int[10];

        itemNames[0] = "Apple";
        itemPrices[0] = 0.99;
        itemStocks[0] = 10;
        Scanner sc = new Scanner(System.in); // Requirement: Use a Scanner [cite: 30]

        while(true) { // Requirement: while(true) loop [cite: 30]
            System.out.println("\n1 for View, 2 for Restock, 3 to Exit");
            int choice = sc.nextInt();

            if (choice == 1) {
                printInventory(itemNames, itemPrices, itemStocks); // Integration [cite: 31]
            } else if (choice == 2) {
                System.out.print("Enter item name: ");
                String name = sc.next();
                System.out.print("Enter amount: ");
                int amount = sc.nextInt();
                restockitem(itemNames, itemStocks, name, amount); // Integration [cite: 31]
            } else if (choice == 3) {
                System.out.println("Exiting...");
                break; // Requirement: Exit option [cite: 31]
            }
        }
        sc.close();
    
    }
    public static void restockitem(String[] names, int[] stocks, String target, int amount) {
    boolean found = false;
    for (int i = 0; i < names.length; i++) {
       
        if (names[i] != null && names[i].equalsIgnoreCase(target)) {
            stocks[i] += amount; 
            System.out.println("Successfully restocked " + target);
            found = true;
            break; 
        }
    }

    
    if (!found) {
        System.out.println("Item not found.");
    }
}
}