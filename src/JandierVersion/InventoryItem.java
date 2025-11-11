package JandierVersion;

import java.util.ArrayList;
import java.util.List;

public class InventoryItem{
    private Product product;
    private int qtyTotal;
    private int qtyReserved;
    private int qtyReorder;
    private int qtyLow;
    private double salesPrice;
    private List<Product> products;
    private List<Product> reservedProducts;

    public InventoryItem(Product product, int qtyTotal, double salesPrice) {
        this.product = product;
        this.salesPrice = salesPrice;
        this.qtyTotal = qtyTotal;
    }

    public InventoryItem(int qtyTotal, double salesPrice) {
        this.qtyTotal = qtyTotal;
        this.salesPrice = salesPrice;
    }

    public InventoryItem(Product product) {
        this.product = product;
        products = new ArrayList<>();
        products.add(product);
    }

    @Override
    public String toString() {
        return "JandierVersion.InventoryItem{" +
                "product=" + product +
                ", qtyTotal=" + qtyTotal +
                ", qtyReserved=" + qtyReserved +
                ", qtyReorder=" + qtyReorder +
                ", qtyLow=" + qtyLow +
                ", salesPrice=" + salesPrice +
                '}';
    }

    public Product getProduct() {
        return product;
    }

    public int getQtyTotal() {
        return qtyTotal;
    }

    public int getQtyReserved() {
        return qtyReserved;
    }

    public int getQtyReorder() {
        return qtyReorder;
    }

    public int getQtyLow() {
        return qtyLow;
    }

    public double getSalesPrice() {
        return salesPrice;
    }

    public List<Product> getProducts() {
        return products;
    }

    public List<Product> getReservedProducts() {
        return reservedProducts;
    }

    public void setQtyReserved(int qtyReserved) {
        this.qtyReserved = qtyReserved;
    }

    public void reserveItem(Product product) {

        if (products.contains(product)) {
            if (qtyTotal > 0) {
                setQtyReserved(qtyReserved++);
                System.out.println("JandierVersion.Product reserved!");

            }
        }
        System.out.println("JandierVersion.Product does not exist or there is no stock!");
    }

    public void releaseItem(Product product) {
        if (products.contains(product)) {
            qtyReserved--;
            System.out.println("JandierVersion.Product released");
            return;
        }
        System.out.println("JandierVersion.Product does not exist!");
    }

    public void sellItem(Product product) {
        if (products.contains(product)) {
            qtyTotal--;
            System.out.println("JandierVersion.Product sold!");
        }
        System.out.println("JandierVersion.Product does not exist!");

    }


}
