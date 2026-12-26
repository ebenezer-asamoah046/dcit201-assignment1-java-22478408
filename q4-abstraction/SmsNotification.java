// Name: Asamoah Ebenezer Adjei
// Student ID: 224784808
// Question: 4

public class SmsNotification extends Notification implements Schedulable {
    
    public SmsNotification(String recipient, String message){
        super(recipient, message);
    }

    @Override
    public String getChannel(){
        return "SMS";
    }

    @Override
    public boolean isValidRecipient(){
        return getRecipient().matches("0[0-9]{9}");
    }

    @Override
    public double getCost() {
        double units = Math.ceil(getMessage().length() / 160.0);
        return units * 0.05;
    }

    @Override
    public String schedule(String dateTime){
        return String.format("SMS scheduled for %s at %s", getRecipient(), dateTime);
    }

}
