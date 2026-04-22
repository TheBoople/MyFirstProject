import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        // TODO A1: Ask the user for item name, price, and quantity
        // Example:
        // Item: Milk
        // Price: 3.49
        // Quantity: 2
            System.out.print("Please enter the item you're purchasing: ");
            String item = sc.nextLine();
            System.out.print("What is the cost of the item you're purchasing?: ");
            double Price = sc.nextDouble();
            System.out.print("How many of said item will you be purchasing?: ");
            int Quantity = sc.nextInt();

            double totalCost = Price * Quantity;
        // TODO C1: Create a FileWriter for "receipt.txt"
            FileWriter writer = new FileWriter("receipt.txt");
        // TODO C2: Write all purchase details to the file
            writer.write("Item: " + item + "\nPrice:  " + Price + "\nQuantity: " + Quantity + "\nTotal Cost: " + totalCost);
        // TODO C3: Close the FileWriter and print "Receipt saved!"
            writer.close();
            System.out.println("Receipt Saved!");

    }
}