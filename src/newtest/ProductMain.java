//package newtest;
//
//import java.util.NoSuchElementException;
//
//public class ProductMain {
//    public static void main(String[] args) {
//        Inventory inventory = new Inventory();
//        Product laptop = new Product("Laptop", "P001", 250000, 5);
//        inventory.addProduct(laptop);
//        inventory.addProduct("Mouse", "P002", 5000, 10);
//        inventory.checkStock("P001");
//
//        try {
//
//            inventory.removeStock("P001", 2);
//
//        } catch (
//                IllegalArgumentException |
//                IllegalStateException |
//                NoSuchElementException e
//        ) {
//
//            System.out.println("Error: " + e.getMessage());
//        }
//
//        inventory.checkStock("P001");
//
//        try {
//
//            inventory.removeStock("P002", 20);
//
//        } catch (
//                IllegalArgumentException |
//                IllegalStateException |
//                NoSuchElementException e
//        ) {
//
//            System.out.println("Error: " + e.getMessage());
//        }
//
//        double totalValue = inventory.calculateStockValue();
//
//        System.out.println(
//                "Total Inventory Value: ₦" + totalValue
//        );
//
//    }
//}
