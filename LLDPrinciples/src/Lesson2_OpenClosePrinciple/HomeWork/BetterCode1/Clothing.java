package Lesson2_OpenClosePrinciple.HomeWork.BetterCode1;

public class Clothing implements Product{

    double price;

    public Clothing(double price) {
        this.price = price;
    }
    @Override
    public double getPrice() {
        return price * 0.20;
    }
}
