package Lesson_3_LiskovSubstitutionPrinciple.ProblematicCode;

public abstract class CreditCard {

    private String ccNumber;

    private String ownerName;

    private String cvv;

    public void setCcNumber(String ccNumber) {
        this.ccNumber = ccNumber;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }

    public abstract void tapAndPay();

    public abstract void onlineTransfer();

    public abstract void swipeAndPay();

    public abstract void mandatePayments();

    public abstract void upiPayment() throws NoSuchMethodException;

    public void displayCreditCardDetails() {
        System.out.println("CC Number: " + ccNumber + " Owner name is: " + ownerName);
    }
}
