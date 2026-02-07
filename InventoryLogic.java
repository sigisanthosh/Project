package inventory;




import java.util.Scanner;

public class InventoryLogic {

 Inventory inv = new Inventory();
 Scanner sc = new Scanner(System.in);

 public void addItem() {
     System.out.println("Enter Item ID:");
     inv.itemId = sc.nextInt();

     System.out.println("Enter Item Name:");
     inv.itemName = sc.next();

     System.out.println("Enter Quantity:");
     inv.quantity = sc.nextInt();

     System.out.println("Enter Price:");
     inv.price = sc.nextDouble();

     System.out.println("Item added successfully!");
 }

 public void viewItem() {
     System.out.println("\n----- Inventory Details -----");
     System.out.println("Item ID   : " + inv.itemId);
     System.out.println("Item Name : " + inv.itemName);
     System.out.println("Quantity  : " + inv.quantity);
     System.out.println("Price     : " + inv.price);
 }
}