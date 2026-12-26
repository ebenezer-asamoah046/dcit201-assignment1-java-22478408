// Name: Asamoah Ebenezer Adjei
// Student ID: 224784808
// Question: 4

import java.util.List;
import java.util.ArrayList;

public class NotificationTest {
    public static void main(String[] args) {

        List<Notification> notifications = new ArrayList<>();

        PushNotification push = new PushNotification(
            "tok_241234567",
            "Your account has been credited successfully."
        );

        PushNotification invalidPush = new PushNotification(
            "12345",
            "Your transaction could not be completed."
        );

        EmailNotification email = new EmailNotification(
            "ebenezer123@gmail.com",
            "Welcome to our platform. Your account has been created successfully."
        );

        SmsNotification sms = new SmsNotification(
            "0551234567",
            "Dear customer, your account has been successfully updated. Thank you for choosing our services. We appreciate your continued support and look forward to serving you better. Please contact our support team if you need assistance."
        );

        notifications.add(push);
        notifications.add(invalidPush);
        notifications.add(email);
        notifications.add(sms);

        NotificationService service = new NotificationService(notifications);

        service.sendAll();
        service.scheduleAll("2026-12-27 09:00");

    }  
}  
