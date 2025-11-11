package JandierVersion;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class Cart {
    private int id;
    private Map<Product, Integer> products;
    private String type;
    private LocalDate date;

    public Cart(int id, String type, LocalDate date) {
        this.id = id;
        this.type = type;
        this.date = date;
        products = new HashMap<>();
    }

    @Override
    public String toString() {
        return "JandierVersion.Cart{" +
                "id=" + id +
                ", type='" + type + '\'' +
                ", date=" + date +
                ", products=" + products +
                '}';
    }

    public void addItem(Product product) {
        InventoryItem inventoryItem = new InventoryItem(product);

        if (product != null) {
            inventoryItem.reserveItem(product);
            products.put(product, inventoryItem.getQtyReserved());
            System.out.println("JandierVersion.Product added to the cart!");
            return;
        }
        System.out.println("JandierVersion.Product does not exist!");
    }

    public void removeItem(Product product) {
        InventoryItem inventoryItem = new InventoryItem(product);
        if (product != null) {
            products.remove(product);
            inventoryItem.releaseItem(product);
            System.out.println("JandierVersion.Product removed from the cart!");

        }
        System.out.println("JandierVersion.Product does not exist!");
    }

    public void printSalesSlip() {
        System.out.println("---Sales Slip---");
        products.forEach((k, v) ->
                System.out.println(k.getName() + " --> $" + k.getSalesPrice() + " --> Quantity = " + v.toString()));
    }
}
