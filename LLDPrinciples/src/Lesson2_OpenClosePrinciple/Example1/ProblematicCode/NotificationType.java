package Lesson2_OpenClosePrinciple.Example1.ProblematicCode;

public enum NotificationType {

    SMS,

    EMAIL,

    WHATSAPP;

    public void sendSMSNotification() {
        System.out.println("Sending SMS");
    }

    public void sendEmailNotification() {
        System.out.println("Sending Email");
    }

    public void sendWhatsAppNotification() {
        System.out.println("Sending WhatsApp Notification");
    }
}
