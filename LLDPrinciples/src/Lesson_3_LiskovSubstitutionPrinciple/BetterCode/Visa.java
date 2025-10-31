package Lesson_3_LiskovSubstitutionPrinciple.BetterCode;

public class Visa extends CreditCard implements InternationalCompatibleCreditCard{

    @Override
    public void tapAndPay() {
        System.out.println("Tap and Pay implementation of Visa");
    }

    @Override
    public void onlineTransfer() {
        System.out.println("Online transfer implementation of Visa");
    }

    @Override
    public void swipeAndPay() {
        System.out.println("Swipe and Pay implementation of Visa");
    }

    @Override
    public void mandatePayments() {
        System.out.println("Mandate Payment implementation of Visa");
    }


    @Override
    public void internationalPayment() {
        System.out.println("International Payment of VISA");
    }
}
