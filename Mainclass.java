package inventory;




import java.util.Scanner;

public class Mainclass {
 public static void main(String[] args) {

     InventoryLogic logic = new InventoryLogic();
     Scanner sc = new Scanner(System.in);
     int choice;

     do {
         System.out.println("\n=== Inventory Management System ===");
         System.out.println("1. Add Item");
         System.out.println("2. View Item");
         System.out.println("3. Exit");
         System.out.print("Enter your choice: ");

         choice = sc.nextInt();

         switch (choice) {
             case 1:
                 logic.addItem();
                 break;

             case 2:
                 logic.viewItem();
                 break;

             case 3:
                 System.out.println("Thank you!");
                 break;

             default:
                 System.out.println("Invalid choice!");
         }

     } while (choice != 3);
 }
}