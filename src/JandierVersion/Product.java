package JandierVersion;

public class Product extends InventoryItem{
    private final String sku;
    private final String name;
    private final String manufacturer;
    enum category{
        FRUIT, VEGETABLE, DAIRY, MEAT, FISH, CHICKEN, SNACK
    }

    public Product(int qtyTotal, double salesPrice, String sku, String name, String manufacturer) {
        super(qtyTotal, salesPrice);
        this.sku = sku;
        this.name = name;
        this.manufacturer = manufacturer;
    }

    @Override
    public String toString() {
        return "JandierVersion.Product{" +
                "sku='" + sku + '\'' +
                ", name='" + name + '\'' +
                ", manufacturer='" + manufacturer + '\'' +
                '}';
    }

    public String getName() {
        return name;
    }
}
