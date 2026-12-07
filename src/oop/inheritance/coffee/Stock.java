package oop.inheritance.coffee;

public class Stock {

    private Coffee coffee;
    private int stockQuantity;
    private double stockPrice;

    Stock(String stockName, int stockQuantity){
        coffee.setCoffeeType(CoffeeType.CAPPUCINO);
        this.stockQuantity = stockQuantity;
    }

    public void collectStock(Coffee coffee, int stockQuantity){
        this.coffee = coffee;
        this.stockQuantity = stockQuantity;
    }

    public String getStock(){
        return this.coffee + " " + this.stockQuantity + " " + stockPrice;
    }

    public int getStockQuantity(){
        return this.stockQuantity;
    }

    public Coffee getStockName(){
        return this.coffee;
    }

    public void setStockPrice(double price){
        this.stockPrice = price;
    }

    public double getStockPrice(){
        return this.stockPrice;
    }
}