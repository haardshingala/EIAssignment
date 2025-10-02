package com.task1.behavioral.observer;


public class Stock extends Subject {
    private String stockName;
    private double price;

    public Stock(String stockName, double price) {
        this.stockName = stockName;
        this.price = price;
    }

   
    public void setPrice(double price) {
        this.price = price;
        notifyObservers("Stock " + stockName + " price updated to " + price);
    }

    public double getPrice() {
        return price;
    }

    public String getStockName() {
        return stockName;
    }
}
