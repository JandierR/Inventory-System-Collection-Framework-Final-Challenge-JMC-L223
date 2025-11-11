public class Product {
    private final String sku;
    private final String name;
    private final String manufacturer;
    enum category{
        FRUIT, VEGETABLE, DAIRY, MEAT, FISH, CHICKEN, SNACK
    }

    public Product(String sku, String name, String manufacturer) {
        //I have to change the sku format
        this.sku = sku;
        this.name = name;
        this.manufacturer = manufacturer;
    }
    @Override
    public String toString() {
        return "Product{" +
                "sku='" + sku + '\'' +
                ", name='" + name + '\'' +
                ", manufacturer='" + manufacturer + '\'' +
                '}';
    }

}
