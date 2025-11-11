package JandierVersion;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Product apple = new Product(10, 1, "Apple-red", "Apple", "El valle");
        Cart cart = new Cart(1000, "Physical", LocalDate.now());
        InventoryItem inventoryItem = new InventoryItem(apple);
        cart.addItem(apple);
        cart.printSalesSlip();

    }
}
