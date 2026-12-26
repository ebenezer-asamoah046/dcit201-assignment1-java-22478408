// Name: Asamoah Ebenezer Adjei
// Student ID: 22478408
// Question: 4

import java.util.List;
import java.util.ArrayList;

public class NotificationService {
    private List<Notification> notifications;

    public NotificationService(List<Notification> notifications) {
        this.notifications = new ArrayList<>(notifications);
    }

    public void add(Notification notification) {
        this.notifications.add(notification);
    }

    public double sendAll() {
        double totalCost = 0.0;

        for (Notification notification : notifications) {

            String result = notification.send();

            System.out.println(result);

            if (notification.isValidRecipient()) {
                totalCost += notification.getCost();
            }
        }

        System.out.printf("Total cost: GHS %.2f%n", totalCost);

        return totalCost;
    }

    public void scheduleAll(String time) {

        for (Notification notification : notifications) {

            if (notification.isValidRecipient() &&
                    notification instanceof Schedulable) {

                Schedulable schedulable = (Schedulable) notification;

                System.out.println(schedulable.schedule(time));
            }
        }
    }
}
