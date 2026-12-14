/**
 * Represents a menu item in a coffee shop.
 */
public class MenuItem {
    private String itemId;
    private String itemName;
    private double price;
    private String category;

    /**
     * Default constructor initializing a placeholder menu item.
     */
    public MenuItem() {
        this.itemId = "M000";
        this.itemName = "Unknown Menu";
        this.price = 0.0;
        this.category = "General";
    }

    /**
     * Parameterized constructor initializing all attributes of a menu item.
     *
     * @param itemId   unique menu item code
     * @param itemName display name of the menu item
     * @param price    unit price in THB
     * @param category menu category (e.g., Coffee, Tea, Bakery)
     */
    public MenuItem(String itemId, String itemName, double price, String category) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.price = price;
        this.category = category;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    /**
     * Displays the menu item details in the format:
     * "[itemId] itemName (category)
     * price บาท"
     */
    public void displayInfo() {
        System.out.printf("[%s] %s (%s)%n%.2f บาท%n", itemId, itemName, category, price);
    }

    /**
     * Calculates the total price for the given quantity.
     *
     * @param quantity number of cups or pieces ordered
     * @return total price in THB
     */
    public double calculateTotal(int quantity) {
        if (quantity < 0) {
            return 0.0;
        }
        return this.price * quantity;
    }
}
