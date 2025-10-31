package Lesson2_OpenClosePrinciple.HomeWork.BetterCode1ChatGPT;

import java.util.List;

public class DiscountCalculator {

    public void calculateDiscount(List<Product> products) {
        for(Product p: products) {
            System.out.println(p.getBasePrice() * p.getDiscount());
        }
    }
}
