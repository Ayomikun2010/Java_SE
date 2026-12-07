package oop.inheritance.coffee;

public class CoffeShop implements Shop {

    private Stock stock;
    private Student student;
    private ShopOwner shopOwner;

    @Override
    public void collectStock(Stock stockItems) {
        this.stock = stockItems;
    }

    public String getStockName(Stock stock){
        return this.stock.getStock();
    }

    public int getStockQuantity(){
        return this.stock.getStockQuantity();
    }

    public void setStockPrice(double _stockPrice){
         this.stock.setStockPrice(_stockPrice);
    }

    public double getPrice(){
        return this.stock.getStockPrice();
    }

    @Override
    public String toString() {
        return stock.getStock();
    }

    public void issueCoffee(Stock stock, Student student){
        this.stock = stock;
        this.student = student;

        CoffeShop coffeeShop;
//        int stockQty = coffeeShop.getStockQuantity();
//        double stockPrc = coffeeShop.getPrice();
//
//        if(stockQty < 1) {
//            System.out.println("We are out of coffee");
//        } else {
//            stock.getStockQuantity();
//        }

//        if(stockPrc == ){
//
//            System.out.println("Thank you for buying from here");
//        } else {
//            System.out.println("Inadequate funds");
//        }
    }
}
