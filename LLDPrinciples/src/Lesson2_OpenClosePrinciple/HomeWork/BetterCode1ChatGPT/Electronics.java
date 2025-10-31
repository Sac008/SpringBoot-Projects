package Lesson2_OpenClosePrinciple.HomeWork.BetterCode1ChatGPT;

public class Electronics implements Product{

    double price;

    public Electronics(double price) {
        this.price = price;
    }

    @Override
    public double getBasePrice() {
        return price;
    }

    @Override
    public double getDiscount() {
        return 0.10;
    }
}
