package Lesson_3_LiskovSubstitutionPrinciple.BetterCode;

public class MasterCard extends CreditCard implements InternationalCompatibleCreditCard {

    @Override
    public void tapAndPay() {
        System.out.println("Tap and Pay implementation of MasterCard");
    }

    @Override
    public void onlineTransfer() {
        System.out.println("Online transfer implementation of MasterCard");
    }

    @Override
    public void swipeAndPay() {
        System.out.println("Swipe and Pay implementation of MasterCard");
    }

    @Override
    public void mandatePayments() {
        System.out.println("Mandate Payment implementation of MasterCard");
    }

    @Override
    public void internationalPayment() {
        System.out.println("International Payment of VISA");
    }
}
