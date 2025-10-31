package Lesson2_OpenClosePrinciple.HomeWork.BetterCode1ChatGPT;

public class Clothing implements Product{

    double price;

    public Clothing(double price) {
        this.price = price;
    }
    @Override
    public double getBasePrice() {
        return price;
    }

    @Override
    public double getDiscount() {
        return 0.20;
    }
}
