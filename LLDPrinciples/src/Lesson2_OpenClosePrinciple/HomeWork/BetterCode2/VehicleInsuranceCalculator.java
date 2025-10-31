package Lesson2_OpenClosePrinciple.HomeWork.BetterCode2;

import Lesson2_OpenClosePrinciple.HomeWork.ProblematicCode2.InsuranceQuote;

public class VehicleInsuranceCalculator {

    public InsuranceQuote calculateInsurance(Vehicle vehicle) {
        return vehicle.getInsuranceQuote();
    }
}