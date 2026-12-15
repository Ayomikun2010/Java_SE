package newtest;

import java.util.ArrayList;
import java.util.NoSuchElementException;

public class Product {
    private String productName;
    private String productID;
    private double price;
    private int quantity;

    public Product(String productName, String productID, double price, int quantity) {
        if (price < 0) {
            throw new IllegalArgumentException("Product price cannot be negative.");
        }

        if (quantity < 0) {
            throw new IllegalArgumentException("Product quantity cannot be negative.");
        }

        this.productName = productName;
        this.productID = productID;
        this.price = price;
        this.quantity = quantity;
    }

    public String getProductName() {
        return productName;
    }

    public String getProductID() {
        return productID;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void reduceQuantity(int quantityToRemove) {
        if (quantityToRemove <= 0) {
            throw new IllegalArgumentException("Quantity to remove must be greater than zero.");
        }

        if (quantityToRemove > quantity) {
            throw new IllegalStateException("Not enough stock available.");
        }
        quantity = quantity - quantityToRemove;
    }

}



class Inventory {
    private ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }
        products.add(product);
        System.out.println(
                product.getProductName() + " added successfully.");
    }


    public void addProduct(String productName, String productID, double price, int quantity) {
        Product product = new Product(productName, productID, price, quantity);
        addProduct(product);
    }

    private Product findProductByID(String productID) {
        for (Product product : products) {
            if (product.getProductID().equals(productID)) {
                return product;
            }
        }
        throw new NoSuchElementException("Product with ID " + productID + " was not found.");
    }

    public void removeStock(String productID, int quantityToRemove) {
        Product product = findProductByID(productID);
        product.reduceQuantity(quantityToRemove);
        System.out.println(quantityToRemove + " units of " + product.getProductName() + " removed successfully.");
    }

    public void checkStock(String productID) {
        Product product = findProductByID(productID);
        System.out.println(product.getProductName() + " available quantity: " + product.getQuantity());
    }

    public double calculateStockValue() {
        double totalValue = 0;
        for (Product product : products) {
            double productValue = product.getPrice() * product.getQuantity();
            totalValue = totalValue + productValue;
        }
        return totalValue;
    }

}




