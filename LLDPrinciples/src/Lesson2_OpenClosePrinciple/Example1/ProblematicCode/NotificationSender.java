package Lesson2_OpenClosePrinciple.Example1.ProblematicCode;

import java.util.List;

public class NotificationSender {

    public void sendNotifications(List<NotificationType> notifications) {
        for(NotificationType type : notifications) {
            if(type == NotificationType.EMAIL) {
                type.sendEmailNotification();
            }
            else if(type == NotificationType.SMS) {
                type.sendSMSNotification();
            }

            else if(type == NotificationType.WHATSAPP) {
                type.sendWhatsAppNotification();
            }
        }
    }
}