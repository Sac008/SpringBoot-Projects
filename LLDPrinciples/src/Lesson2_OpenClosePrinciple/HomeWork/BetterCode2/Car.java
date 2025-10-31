package Lesson2_OpenClosePrinciple.HomeWork.BetterCode2;

import Lesson2_OpenClosePrinciple.HomeWork.ProblematicCode2.InsuranceQuote;

public class Car implements Vehicle{
    @Override
    public InsuranceQuote getInsuranceQuote() {
        return new InsuranceQuote(/* some parameters */);
    }
}
