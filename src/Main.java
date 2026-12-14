/**
 * Entry point to test the MenuItem class for the coffee shop menu system.
 */
public class Main {
    public static void main(String[] args) {
        // Test Default Constructor
        MenuItem defaultItem = new MenuItem();

        // Create at least 3 MenuItem objects using the Parameterized Constructor
        MenuItem espresso = new MenuItem("M001", "Espresso", 60.0, "Coffee");
        MenuItem greenTea = new MenuItem("M002", "Green Tea", 55.0, "Tea");
        MenuItem croissant = new MenuItem("M003", "Croissant", 75.0, "Bakery");

        System.out.println("=== Coffee Shop Menu ===");
        espresso.displayInfo();
        System.out.println();
        greenTea.displayInfo();
        System.out.println();
        croissant.displayInfo();
        System.out.println();
        System.out.println("--- Default Constructor Test ---");
        defaultItem.displayInfo();

        System.out.println();
        System.out.println("=== Order Summary ===");
        int espressoQty = 2;
        int greenTeaQty = 3;
        int croissantQty = 4;

        double espressoTotal = espresso.calculateTotal(espressoQty);
        double greenTeaTotal = greenTea.calculateTotal(greenTeaQty);
        double croissantTotal = croissant.calculateTotal(croissantQty);
        double grandTotal = espressoTotal + greenTeaTotal + croissantTotal;

        System.out.printf("%s x %d = %.2f บาท%n", espresso.getItemName(), espressoQty, espressoTotal);
        System.out.printf("%s x %d = %.2f บาท%n", greenTea.getItemName(), greenTeaQty, greenTeaTotal);
        System.out.printf("%s x %d = %.2f บาท%n", croissant.getItemName(), croissantQty, croissantTotal);
        System.out.printf("Grand Total: %.2f บาท%n", grandTotal);
    }
}
