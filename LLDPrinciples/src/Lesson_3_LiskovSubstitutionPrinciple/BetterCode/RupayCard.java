package Lesson_3_LiskovSubstitutionPrinciple.BetterCode;

public class RupayCard extends CreditCard implements UpiCompatibleCreditCard {

    @Override
    public void tapAndPay() {
        System.out.println("Tap and Pay implementation of RupayCard");
    }

    @Override
    public void onlineTransfer() {
        System.out.println("Online transfer implementation of RupayCard");
    }

    @Override
    public void swipeAndPay() {
        System.out.println("Swipe and Pay implementation of RupayCard");
    }

    @Override
    public void mandatePayments() {
        System.out.println("Mandate Payment implementation of RupayCard");
    }

    @Override
    public void upiPayment() {
        System.out.println("Upi Payment implementation of RupayCard");
    }
}
