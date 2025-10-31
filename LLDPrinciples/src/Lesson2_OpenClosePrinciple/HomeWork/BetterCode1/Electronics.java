package Lesson2_OpenClosePrinciple.HomeWork.BetterCode1;

public class Electronics implements Product {

    double price;
    public Electronics(double price) {
        this.price = price;
    }
    @Override
    public double getPrice() {
        return price * 0.10;
    }
}
