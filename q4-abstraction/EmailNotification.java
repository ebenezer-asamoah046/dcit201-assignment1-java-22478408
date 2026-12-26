// Name: Asamoah Ebenezer Adjei
// Student ID: 224784808
// Question: 4

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }
    
    @Override
    public String getChannel(){
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String email = getRecipient();

        int atPosition = email.indexOf("@");
        int dotIndex = email.indexOf('.', atPosition + 1);

        return atPosition != -1 && dotIndex != -1;
    }

    @Override
    public double getCost(){
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format("Email scheduled for %s at %s", getRecipient(), dateTime);
    }
}
