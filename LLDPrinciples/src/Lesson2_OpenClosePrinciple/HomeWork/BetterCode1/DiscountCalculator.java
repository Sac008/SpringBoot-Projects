package Lesson2_OpenClosePrinciple.HomeWork.BetterCode1;

import java.util.List;

public class DiscountCalculator {

    public void calculateDiscount(List<Product> products) {
        for(Product prod : products) {
            System.out.println(prod.getPrice());
        }
    }
}
